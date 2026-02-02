package Services;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import org.omg.PortableInterceptor.SYSTEM_EXCEPTION;
import org.openqa.selenium.*;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Select;
import ru.yandex.qatools.ashot.AShot;
import ru.yandex.qatools.ashot.Screenshot;
import ru.yandex.qatools.ashot.comparison.ImageDiff;
import ru.yandex.qatools.ashot.comparison.ImageDiffer;
import ru.yandex.qatools.ashot.shooting.ShootingStrategies;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Verification {
    private GlobalVariables globalVariables;
    ExtentReports extent;
    ExtentTest test;

    public Verification(GlobalVariables globalVariables2){
        globalVariables=globalVariables2;
    }


    //***********************************************************
    //*************TITLE FUNCTIONS************************
    //***********************************************************
    public void Title(String data){
        System.out.println(globalVariables.driver.getTitle());
        globalVariables.softAssertion.assertEquals(globalVariables.driver.getTitle(),data);
        if (globalVariables.driver.getTitle().equals(data)){
            globalVariables.commonFunc.logPass(null,"<b>Object: </b> Title <br /><b>Verification: </b>" + data);

        }
        else{
            globalVariables.commonFunc.logFail(null,"<b>Object: </b>Title <br /><b>Verification: </b> Failed. <br />Expected: " + data + "<br />Actual: " + globalVariables.driver.getTitle());
        }
    }

    //***********************************************************
    //*************IMAGE COMPARISON FUNCTIONS************************
    //***********************************************************
    public void compareImages(WebElement obj, String path) throws IOException {
        if (obj != null) {
            JavascriptExecutor jse = (JavascriptExecutor) globalVariables.driver;
            jse.executeScript("arguments[0].scrollIntoView()", obj);
            String coordinates[] = {"", ""};
            coordinates[0] = globalVariables.commonFunc.coordinatesFetch(obj, "x");
            coordinates[1] = globalVariables.commonFunc.coordinatesFetch(obj, "y");
            BufferedImage expectedImage = null;
            try {
                expectedImage = ImageIO.read(new File(System.getProperty("user.dir") + path));
            } catch (Exception e) {
                System.out.println(e.getMessage());

            }

            // Get entire page screenshot
            File screenshot = ((TakesScreenshot) globalVariables.driver).getScreenshotAs(OutputType.FILE);
            BufferedImage fullImg = null;
            try {
                fullImg = ImageIO.read(screenshot);
            } catch (Exception e) {
                System.out.println("Exception - Trying to read Screenshot, Verification.Java|compareImages");
            }

            // Get the location of element on the page
            Point point = new Point(0, 0);
            point.x = (int) Math.round(Double.valueOf(coordinates[0]));
            point.y = (int) Math.round(Double.valueOf(coordinates[1]));

            // Get width and height of the element
            int eleWidth = obj.getSize().getWidth();
            int eleHeight = obj.getSize().getHeight();

            // Crop the entire page screenshot to get only element screenshot
            BufferedImage actualImage = null;
            if (fullImg!=null) {
                Screenshot flyerPhotoScreenshot = new AShot().shootingStrategy(ShootingStrategies.viewportPasting(1000)).takeScreenshot(globalVariables.driver, obj);
                actualImage = flyerPhotoScreenshot.getImage();
                ImageIO.write(actualImage, "png", new File(System.getProperty("user.dir")+"\\savedasdad.png"));
            }

            ImageDiffer imgDiff = new ImageDiffer();
            ImageDiff diff=null;
            if (actualImage!=null && expectedImage!=null) {
                diff = imgDiff.makeDiff(actualImage, expectedImage);
                globalVariables.softAssertion.assertFalse(diff.withDiffSizeTrigger(5000).hasDiff(), "Images are Same");
                if (!diff.withDiffSizeTrigger(5000).hasDiff()) {
                    globalVariables.commonFunc.logPass(obj, "Image Verified : " + path);
                } else {
                    try {
                        globalVariables.commonFunc.logFail(obj, "Image Verification failed : " + path);
                        DateFormat dateFormat = new SimpleDateFormat("yyyyMMddHHmmss ");
                        Date date = new Date();
                        String date1 = dateFormat.format(date);
                        String imagePath = System.getProperty("user.dir") + "\\test-output\\extentReports\\" + date1 + "_1.png";
                        ImageIO.write(diff.getMarkedImage(), "png", new File(imagePath));
                        globalVariables.test.addScreenCaptureFromPath(imagePath);
                        imagePath = System.getProperty("user.dir") + "\\test-output\\extentReports\\" + date1 + "_2.png";
                        ImageIO.write(expectedImage, "png", new File(imagePath));
                        globalVariables.test.addScreenCaptureFromPath(imagePath);
                        imagePath = System.getProperty("user.dir") + "\\test-output\\extentReports\\" + date1 + "_3.png";
                        ImageIO.write(actualImage, "png", new File(imagePath));
                        globalVariables.test.addScreenCaptureFromPath(imagePath);
                    } catch (Exception e) {
                        System.out.println("Exception - Trying to write Screenshot, Verification.Java|compareImages");
                    }
                }
            }

        }
    }

    public void vHighLightElement(RemoteWebDriver driver, WebElement weElement) {
        driver.executeScript("arguments[0].setAttribute('style', 'background: yellow; border: 2px solid red;');",
                weElement);
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            globalVariables.commonFunc.logFail(null,e.getMessage());
        }
        driver.executeScript("arguments[0].setAttribute('style','border: solid 2px white');", weElement);
    }

    public void verifyObjText(WebElement obj,String name,String data) {
        if (obj != null) {
            JavascriptExecutor jse = (JavascriptExecutor) globalVariables.driver;
            jse.executeScript("arguments[0].scrollIntoView()", obj);
            globalVariables.softAssertion.assertEquals(obj.getText().replace(" \n","\n").trim(), data.replace(" \n","\n").replace("&amp;","&").trim());
            if (obj.getText().replace(" \n","\n").trim().compareTo(data.replace(" \n","\n").replace("&amp;","&").trim()) == 0) {
                globalVariables.commonFunc.logPass(obj, "<b>Object: </b>" + name + "<br /><b>Verification: </b>" + data.trim());
            } else {
                globalVariables.commonFunc.logFail(obj, "<b>Object: </b>" + name + "<br /><b>Expected: </b>" + data.trim() + "<br /><b>Actual: </b>" + obj.getText().trim());
            }
        }
        else
            System.out.println("WebElement Provided for Verification is NULL");
    }
    public void verifyObjValue(WebElement obj, String name , String data){
        if (obj != null) {
            JavascriptExecutor jse = (JavascriptExecutor) globalVariables.driver;
            jse.executeScript("arguments[0].scrollIntoView()", obj);
            String FieldValue = obj.getAttribute("value");
            if (FieldValue.contains(data)){
                globalVariables.commonFunc.logPass(obj, "<b>Object: </b>" + name + "<br /><b>Verification: </b>" + data.trim());
            } else {
                globalVariables.commonFunc.logFail(obj, "<b>Object: </b>" + name + "<br /><b>Expected: </b>" + data.trim() + "<br /><b>Actual: </b>" + obj.getText().trim());
            }
        }

    }
    public void verifyPhonenumber(WebElement obj, String name, String data){
        if (obj != null) {
            JavascriptExecutor jse = (JavascriptExecutor) globalVariables.driver;
            jse.executeScript("arguments[0].scrollIntoView()", obj);
            String FieldValue = obj.getAttribute("value");
            FieldValue = FieldValue.replace("-","");
            if (FieldValue.contains(name)){
                globalVariables.commonFunc.logPass(obj, "<b>Object: </b>" + name + "<br /><b>Verification: </b>" + data.trim());
            } else {
                globalVariables.commonFunc.logFail(obj, "<b>Object: </b>" + name + "<br /><b>Expected: </b>" + data.trim() + "<br /><b>Actual: </b>" + obj.getText().trim());
            }
        }

    }

    public void verifyDropDownSelectedText(WebElement obj,String name,String data) {
        if (obj != null) {
            JavascriptExecutor jse = (JavascriptExecutor) globalVariables.driver;
            jse.executeScript("arguments[0].scrollIntoView()", obj);
            Select select = new Select(obj);
            WebElement option = select.getFirstSelectedOption();
            String SelectedText = option.getText();
            globalVariables.softAssertion.assertEquals(option.getText().replace(" \n","\n").trim(), data.replace(" \n","\n").replace("&amp;","&").trim());
            if (SelectedText.compareTo(data.replace(" \n","\n").replace("&amp;","&").trim()) == 0) {
                globalVariables.commonFunc.logPass(obj, "<b>Object: </b>" + name + "<br /><b>Verification: </b>" + data.trim());
            } else {
                globalVariables.commonFunc.logFail(obj, "<b>Object: </b>" + name + "<br /><b>Expected: </b>" + data.trim() + "<br /><b>Actual: </b>" + obj.getText().trim());
            }
        }
    }

    public void verifyObjTextCaseInsensitive(WebElement obj,String name,String data) {
        if (obj != null) {
            JavascriptExecutor jse = (JavascriptExecutor) globalVariables.driver;
            jse.executeScript("arguments[0].scrollIntoView()", obj);
            globalVariables.softAssertion.assertEquals(obj.getText().replace(" \n","\n").trim().toLowerCase(), data.replace(" \n","\n").replace("&amp;","&").trim().toLowerCase());
            if (obj.getText().replace(" \n","\n").trim().toLowerCase().compareTo(data.replace(" \n","\n").replace("&amp;","&").trim().toLowerCase()) == 0) {
                globalVariables.commonFunc.logPass(obj, "<b>Object: </b>" + name + "<br /><b>Verification: </b>" + data.trim());
            } else {
                globalVariables.commonFunc.logFail(obj, "<b>Object: </b>" + name + "<br /><b>Expected: </b>" + data.trim() + "<br /><b>Actual: </b>" + obj.getText().trim());
            }
        }
    }

    public void verifyObjTextWithoutNewLine(WebElement obj,String name,String data) {
        if (obj != null) {
            JavascriptExecutor jse = (JavascriptExecutor) globalVariables.driver;
            jse.executeScript("arguments[0].scrollIntoView()", obj);
            globalVariables.softAssertion.assertEquals(obj.getText().replace(" \n","\n").replace("\n","").trim(), data.replace(" \n","\n").replace("\n","").replace("&amp;","&").trim());
            if (obj.getText().replace(" \n","\n").replace("\n","").trim().compareTo(data.replace(" \n","\n").replace("\n","").replace("&amp;","&").trim()) == 0) {
                globalVariables.commonFunc.logPass(obj, "<b>Object: </b>" + name + "<br /><b>Verification: </b>" + data.trim());
            } else {
                globalVariables.commonFunc.logFail(obj, "<b>Object: </b>" + name + "<br /><b>Expected: </b>" + data.trim() + "<br /><b>Actual: </b>" + obj.getText().trim());
            }
        }
    }

    public void verifyObjPartialText(WebElement obj,String name,String data) { //NOT WORKING
        if (obj != null) {
            JavascriptExecutor jse = (JavascriptExecutor) globalVariables.driver;
            jse.executeScript("arguments[0].scrollIntoView()", obj);
            globalVariables.softAssertion.assertTrue(obj.getText().trim().contains(data.trim()));
            if (obj.getText().trim().contains(data.trim())) {
                globalVariables.commonFunc.logPass(obj, "<b>Object: </b>" + name + "<br /><b>Verification: </b>" + data.trim());
            } else {
                globalVariables.commonFunc.logFail(obj, "<b>Object: </b>" + name + "<br /><b>Expected: </b>" + data.trim() + "<br /><b>Actual: </b>" + obj.getText().trim());
            }
        }
    }
    public void verifyObjPartialTextCaseInsensitive(WebElement obj,String name,String data) { //NOT WORKING
        if (obj != null) {
            JavascriptExecutor jse = (JavascriptExecutor) globalVariables.driver;
            jse.executeScript("arguments[0].scrollIntoView()", obj);
            globalVariables.softAssertion.assertTrue(obj.getText().trim().toLowerCase().contains(data.trim().toLowerCase()));
            if (obj.getText().trim().toLowerCase().contains(data.trim().toLowerCase())) {
                globalVariables.commonFunc.logPass(obj, "<b>Object: </b>" + name + "<br /><b>Verification: </b>" + data.trim());
            } else {
                globalVariables.commonFunc.logFail(obj, "<b>Object: </b>" + name + "<br /><b>Expected: </b>" + data.trim() + "<br /><b>Actual: </b>" + obj.getText().trim());
            }
        }
    }

    public void verifyObjDateText(WebElement obj,String name,String data) {
        int DateExp=0,DateActual=0;
        if (obj != null) {
            Pattern p = Pattern.compile("\\d+");
            Matcher m1 = p.matcher(data);
            Matcher m2 = p.matcher(obj.getText());
            if (m1.find()) {
                DateExp = Integer.valueOf(m1.group());
            }
            if (m2.find()) {
                DateActual = Integer.valueOf(m2.group());
            }

            if ( Math.abs(DateExp-DateActual)==1){
                data=data.replace(String.valueOf(DateExp),String.valueOf(DateActual));
            }
            JavascriptExecutor jse = (JavascriptExecutor) globalVariables.driver;
            jse.executeScript("arguments[0].scrollIntoView()", obj);
            globalVariables.softAssertion.assertEquals(obj.getText().replace(" \n","\n").trim(), data.replace(" \n","\n").trim());
            if (obj.getText().replace(" \n","\n").trim().compareTo(data.replace(" \n","\n").trim()) == 0) {
                globalVariables.commonFunc.logPass(obj, "<b>Object: </b>" + name + "<br /><b>Verification: </b>" + data.trim());
            } else {
                globalVariables.commonFunc.logFail(obj, "<b>Object: </b>" + name + "<br /><b>Expected: </b>" + data.trim() + "<br /><b>Actual: </b>" + obj.getText().trim());
            }
        }
    }

    public void verifyObjAttribute(WebElement obj,String name,String attribute,String data) {
        if (obj != null) {
            JavascriptExecutor jse = (JavascriptExecutor) globalVariables.driver;
            jse.executeScript("arguments[0].scrollIntoView()", obj);
            globalVariables.softAssertion.assertEquals(obj.getAttribute(attribute).trim(), data.trim());
            if (obj.getAttribute(attribute).trim().compareTo(data.trim()) == 0) {
                globalVariables.commonFunc.logPass(obj, "<b>Object: </b>" + name + "<br /><b>Verification: </b>" + data.trim());
            } else {
                globalVariables.commonFunc.logFail(obj, "<b>Object: </b>" + name + "<br /><b>Expected: </b>" + data.trim() + "<br /><b>Actual: </b>" + obj.getAttribute(attribute).trim());
            }
        }
    }

    public void verifyRadioSelected(WebElement obj) {
        if (obj != null) {
            JavascriptExecutor jse = (JavascriptExecutor) globalVariables.driver;
            jse.executeScript("arguments[0].scrollIntoView()", obj);
            obj.isSelected();
        }
    }
    public void getHTML5ObjValidity(WebElement obj,boolean ExpectedResult, String data){
        Boolean is_valid = false;
        if (obj != null) {
            JavascriptExecutor js = (JavascriptExecutor) globalVariables.driver;
            is_valid = (Boolean)js.executeScript("return arguments[0].checkValidity();", obj);
            if (is_valid == ExpectedResult){
                globalVariables.commonFunc.logPass(obj, "Field Validation for "+ data + " is Successful");
            }
            else {
                globalVariables.commonFunc.logFail(obj, "Field Validation  " + data + " is not Successful");
            }


        }
    }
    public void getHTML5ObjValidationMessage(WebElement obj, String ExpectedMessage, String data) {
        if (obj != null) {
            JavascriptExecutor jse = (JavascriptExecutor) globalVariables.driver;
            String message = (String) jse.executeScript("return arguments[0].validationMessage;", obj);
            if (message.contains(ExpectedMessage)) {
                globalVariables.commonFunc.logPass(obj, "Field Validation error message for " + data + " is Successfully verified");
            } else {
                globalVariables.commonFunc.logFail(obj, "Field Validation error message for" + data + " is Failed");
            }

        }
    }

    public void verifyObjTextAllLower(WebElement obj,String name,String data) {
        data=data.toLowerCase();
        if (obj != null) {
            JavascriptExecutor jse = (JavascriptExecutor) globalVariables.driver;
            jse.executeScript("arguments[0].scrollIntoView()", obj);
            globalVariables.softAssertion.assertEquals(obj.getText().replace(" \n","\n").toLowerCase().trim(), data.replace(" \n","\n").toLowerCase().trim());
            if (obj.getText().replace(" \n","\n").toLowerCase().trim().compareTo(data.replace(" \n","\n").toLowerCase().trim()) == 0) {
                globalVariables.commonFunc.logPass(obj, "<b>Object: </b>" + name + "<br /><b>Verification: </b>" + data.trim());
            } else {
                globalVariables.commonFunc.logFail(obj, "<b>Object: </b>" + name + "<br /><b>Expected: </b>" + data.replace(" \n","\n").trim() + "<br /><b>Actual: </b>" + obj.getText().replace(" \n","\n").toLowerCase().trim());
            }
        }
    }

    public void verifyObjClass(WebElement obj,String data) {
        if (obj != null) {
            JavascriptExecutor jse = (JavascriptExecutor) globalVariables.driver;
            jse.executeScript("arguments[0].scrollIntoView()", obj);
            globalVariables.softAssertion.assertEquals(obj.getAttribute("class"), data);
            if (obj.getAttribute("class").compareTo(data) == 0) {
                globalVariables.commonFunc.logPass(obj, "<b>Object: </b>" + globalVariables.commonFunc.getObjectDisplayName(obj) + "<br /><b>Verification: </b>" + data);
            } else {
                globalVariables.commonFunc.logFail(obj, "<b>Object: </b>" + globalVariables.commonFunc.getObjectDisplayName(obj) + "<br /><b>Expected: </b>" + data + "<br /><b>Actual: </b>" + obj.getAttribute("class"));
            }
        }
    }



    //***********************************************************
    //*************OBJECT EXISTANCE FUNCTIONS************************
    //***********************************************************

    public void verifyExists(By identifier,boolean test){
        globalVariables.driver.manage().timeouts().implicitlyWait(1, TimeUnit.SECONDS);
        List<WebElement> ShowHelp = globalVariables.commonFunc.findElements(identifier);
        globalVariables.driver.manage().timeouts().implicitlyWait(globalVariables.objTimeout, TimeUnit.SECONDS);
        if (ShowHelp.size()>0 && ShowHelp.get(0).isDisplayed()){
            if (test) {
                globalVariables.commonFunc.logPass(ShowHelp.get(0),"<b>Object: </b>" + identifier.toString() + "<br /><b>Verification: </b>  Exists ");
            }
            else {
                globalVariables.commonFunc.logFail(ShowHelp.get(0),"<b>Object: </b>" + identifier.toString() + "<br /><b>Verification :</b> does not Exists ");
            }
            globalVariables.softAssertion.assertEquals(test, ShowHelp.get(0).isDisplayed());
        }
        else{
            if (!test) {
                globalVariables.commonFunc.logPass(null,"<b>Object: </b>" + identifier.toString() + "<br /><b>Verification :</b> does not Exists ");
            }
            else {
                globalVariables.commonFunc.logFail(null,"<b>Object: </b>" + identifier.toString() + "<br /><b>Verification: </b>  Exists ");
            }
            globalVariables.softAssertion.assertEquals(test, (ShowHelp.size()>0 && ShowHelp.get(0).isDisplayed()));

        }

    }

    public Boolean verifyExists(By identifier){
        globalVariables.driver.manage().timeouts().implicitlyWait(1, TimeUnit.SECONDS);
        List<WebElement> ShowHelp = globalVariables.commonFunc.findElements(identifier);
        globalVariables.driver.manage().timeouts().implicitlyWait(globalVariables.objTimeout, TimeUnit.SECONDS);
        return (ShowHelp.size()>0);
    }

    //***********************************************************
    //*************LINK FUNCTIONS************************
    //***********************************************************
    public void verifyObjectLink(WebElement obj, String data) {
        if (obj != null) {
            JavascriptExecutor jse = (JavascriptExecutor) globalVariables.driver;
            jse.executeScript("arguments[0].scrollIntoView()", obj);
            globalVariables.softAssertion.assertEquals(obj.getAttribute("href"), data);
            if (obj.getAttribute("href").compareTo(data) == 0) {
                globalVariables.commonFunc.logPass(obj, "<b>Object: </b>" + globalVariables.commonFunc.getObjectDisplayName(obj) + "<br /><b>Verification: </b>" + data);
            } else {
                globalVariables.commonFunc.logFail(obj, "<b>Object: </b>" + globalVariables.commonFunc.getObjectDisplayName(obj) + "<br /><b>Expected: </b>" + data + "<br /><b>Actual: </b>" + obj.getAttribute("href"));
            }

        }
    }

    //***********************************************************
    //*************CHECKBOX FUNCTIONS************************
    //***********************************************************
    public void verifyCheckBoxState(WebElement obj,boolean data) {
        if (obj != null) {
            if (obj.getAttribute("checked") == null) {
                if (data) {
                    globalVariables.commonFunc.logFail(obj, "<b>Object: </b>" + globalVariables.commonFunc.getObjectDisplayName(obj) + "<br /><b>Verification:</b> Check/unCheck <br /><b>Actual: </b> un-Checked <br /><b>Expected: </b> Checked");
                } else {
                    globalVariables.commonFunc.logPass(obj, "<b>Object: </b>" + globalVariables.commonFunc.getObjectDisplayName(obj) + "<br /><b>Verification:</b> Check/unCheck <br /><b>Actual: </b> un-Checked <br /><b>Expected: </b> un-Checked");
                }
            } else {
                if (!data) {
                    globalVariables.commonFunc.logFail(obj, "<b>Object: </b>" + globalVariables.commonFunc.getObjectDisplayName(obj) + "<br /><b>Verification:</b> Check/unCheck <br /><b>Actual: </b> Checked <br /><b>Expected: </b> un-Checked");
                } else {
                    globalVariables.commonFunc.logPass(obj, "<b>Object: </b>" + globalVariables.commonFunc.getObjectDisplayName(obj) + "<br /><b>Verification:</b> Check/unCheck <br /><b>Actual: </b> Checked <br /><b>Expected: </b> Checked");
                }
            }

        }
    }

    //***********************************************************
    //*************DROPDOWN FUNCTIONS************************
    //***********************************************************
    public void verifyDropDownValue(WebElement obj,String data) {
        if (obj != null) {
            Select dropDownObj = new Select(obj);
            if (dropDownObj.getFirstSelectedOption().getText().compareTo(data) == 0) {
                globalVariables.commonFunc.logPass(obj, "<b>Object: </b>" + globalVariables.commonFunc.getObjectDisplayName(obj) + "<br /><b>Verification:</b> Selected Value <br /><b>Actual: </b>" + dropDownObj.getFirstSelectedOption().getText() + "<br /><b>Expected: </b>" + data);
            } else {
                globalVariables.commonFunc.logFail(obj, "<b>Object: </b>" + globalVariables.commonFunc.getObjectDisplayName(obj) + "<br /><b>Verification:</b> Selected Value <br /><b>Actual: </b>" + dropDownObj.getFirstSelectedOption().getText() + "<br /><b>Expected: </b>" + data);
            }

        }
    }
    public void verifyDropDownValueByLocator(By locator,String data) {
        WebElement obj = globalVariables.commonFunc.findElement(locator);
        if (obj != null) {
            Select dropDownObj = new Select(obj);
            obj = globalVariables.commonFunc.findElement(locator);
            if (dropDownObj.getFirstSelectedOption().getText().compareTo(data) == 0) {
                globalVariables.commonFunc.logPass(obj, "<b>Object: </b>" + globalVariables.commonFunc.getObjectDisplayName(obj) + "<br /><b>Verification:</b> Selected Value <br /><b>Actual: </b>" + dropDownObj.getFirstSelectedOption().getText() + "<br /><b>Expected: </b>" + data);
            } else {
                globalVariables.commonFunc.logFail(obj, "<b>Object: </b>" + globalVariables.commonFunc.getObjectDisplayName(obj) + "<br /><b>Verification:</b> Selected Value <br /><b>Actual: </b>" + dropDownObj.getFirstSelectedOption().getText() + "<br /><b>Expected: </b>" + data);
            }

        }
    }

    public void verifyDropDownValues(WebElement obj,List<String> data) {
        if (obj != null) {
            Select dropDownObj = new Select(obj);
            globalVariables.softAssertion.assertEquals(dropDownObj.getOptions().size(),data.size());
            if (dropDownObj.getOptions().size()==data.size()){
                globalVariables.commonFunc.logPass(obj, "<b>Object: </b>" + globalVariables.commonFunc.getObjectDisplayName(obj) + "<br /><b>Verification:</b> DropDown Items Count <br /><b>Actual: </b>" + dropDownObj.getOptions().size());
            }
            else {
                globalVariables.commonFunc.logFail(obj, "<b>Object: </b>" + globalVariables.commonFunc.getObjectDisplayName(obj) + "<br /><b>Verification:</b> DropDown Items Count <br /><b>Actual: </b>" + dropDownObj.getOptions().size()  + "<br /><b>Expected: </b>" + data.size());
            }


            for (int i=0;i<dropDownObj.getOptions().size();i++){
                globalVariables.softAssertion.assertTrue(data.contains(dropDownObj.getOptions().get(i).getText()));
                if (data.contains(dropDownObj.getOptions().get(i).getText())){
                    globalVariables.commonFunc.logPass(obj, "<b>Object: </b>" + globalVariables.commonFunc.getObjectDisplayName(obj) + "<br /><b>Verification:</b> DropDown Item <br /><b>Actual: </b>" + dropDownObj.getOptions().get(i).getText());
                }
                else {
                    globalVariables.commonFunc.logFail(obj, "<b>Object: </b>" + globalVariables.commonFunc.getObjectDisplayName(obj) + "<br /><b>Verification:</b> DropDown Item <br /><b>Actual: </b>" + dropDownObj.getOptions().get(i).getText());
                }
            }

        }
    }

    public void verifyDropDownValuesWithOrder(WebElement obj,Integer[][] data) {
        if (obj != null) {
            Select dropDownObj = new Select(obj);
            globalVariables.softAssertion.assertEquals(dropDownObj.getOptions().size(),data.length);
            if (dropDownObj.getOptions().size()==data.length){
                globalVariables.commonFunc.logPass(obj, "<b>Object: </b>" + globalVariables.commonFunc.getObjectDisplayName(obj) + "<br /><b>Verification:</b> DropDown Items Count <br /><b>Actual: </b>" + dropDownObj.getOptions().size());
            }
            else {
                globalVariables.commonFunc.logFail(obj, "<b>Object: </b>" + globalVariables.commonFunc.getObjectDisplayName(obj) + "<br /><b>Verification:</b> DropDown Items Count <br /><b>Actual: </b>" + dropDownObj.getOptions().size()  + "<br /><b>Expected: </b>" + data.length);
            }
            int currentCount=0;
            int currentZip=0;
            for (int i=0;i<dropDownObj.getOptions().size();i++){
                currentCount=data[i][1];
                currentZip=data[i][0];
                if (! (currentZip+" (ZipCode)").equals(dropDownObj.getOptions().get(i).getText())) {
                    for (int j=0;j<dropDownObj.getOptions().size();j++){
                        if ((data[j][0]+" (ZipCode)").equals(dropDownObj.getOptions().get(i).getText()) && data[j][1]==currentCount){
                            currentZip=data[j][0];
                        }
                    }
                }
                globalVariables.softAssertion.assertTrue( (currentZip+" (ZipCode)").equals(dropDownObj.getOptions().get(i).getText()));
                if ( (currentZip+" (ZipCode)").equals(dropDownObj.getOptions().get(i).getText())){
                    globalVariables.commonFunc.logPass(obj, "<b>Object: </b>" + globalVariables.commonFunc.getObjectDisplayName(obj) + "<br /><b>Verification:</b> DropDown Item <br /><b>Actual: </b>" + dropDownObj.getOptions().get(i).getText() +"<br /><b>Count: </b>" +currentCount);
                }
                else {
                    globalVariables.commonFunc.logFail(obj, "<b>Object: </b>" + globalVariables.commonFunc.getObjectDisplayName(obj) + "<br /><b>Verification:</b> DropDown Item <br /><b>Actual: </b>" + dropDownObj.getOptions().get(i).getText()+"<br /><b>Count: </b>" +currentCount);
                }
            }

        }
    }

    public void verifyFileInDownloads(String FileName){
        // We need Webelement to show in ExtenReport other than that it has no purpose
        String downloadFilepath= System.getProperty("user.dir")+"\\src\\main\\java\\Downloads\\";
        File downloadPath= new File(downloadFilepath);
        FluentWait<WebDriver> wait = new FluentWait<WebDriver>(globalVariables.driver);
        wait.pollingEvery(1, TimeUnit.SECONDS);
        wait.withTimeout(globalVariables.objTimeout, TimeUnit.SECONDS);
        wait.until(x -> {
            File[] filesInDir = downloadPath.listFiles();
            assert filesInDir != null;
            for (File fileInDir : filesInDir) {
                if (fileInDir.getName().contains(FileName)) {
                    globalVariables.commonFunc.logPass(globalVariables.commonFunc.findElement(By.xpath(".//a[contains(@title,'Home')]")), "<b>Verification:</b> Export <br /><b>Download Location: </b>" + downloadFilepath +"<br /><b>File Name: </b>" +fileInDir.getName());
                    return true;
                }
                globalVariables.commonFunc.logFail(globalVariables.commonFunc.findElement(By.xpath(".//a[contains(@title,'Home')]")), "<b>Verification:</b> Export <br /><b>Download Location: </b>" + downloadFilepath +"<br /><b>File Name: </b>" +fileInDir.getName());
                return false;
            }
            return null;
        });
    }
}
