package Services;

import org.apache.poi.ss.formula.functions.T;
import org.omg.PortableServer.THREAD_POLICY_ID;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.*;


import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;

public class Action {
    private GlobalVariables globalVariables;

    public Action(GlobalVariables GV2) {
        globalVariables = GV2;
    }

    public void scrollToPageTop() {
        //to perform Scroll on application using Selenium
        JavascriptExecutor js = (JavascriptExecutor) globalVariables.driver;
        ;
        js.executeScript("window.scrollBy(0,-350)", "");
    }

    public void scrollToPageDown() {
        //to perform Scroll on application using Selenium
        JavascriptExecutor js = (JavascriptExecutor) globalVariables.driver;
        ;
        js.executeScript("window.scrollBy(0,350)", "");
    }

    //***********************************************************
    //*************TEXTBOX FUNCTIONS******************************
    //***********************************************************

    public void setTextBoxValue(WebElement obj, String data) {
        if (obj != null) {
            obj.isEnabled();
            obj.clear();
            obj.sendKeys(Keys.HOME);
            obj.sendKeys(data);
            globalVariables.commonFunc.logInfo(obj,
                    "<b>Object: </b>" + globalVariables.commonFunc.getObjectDisplayName(obj)
                            + "<br /><b>Action: </b>Written <br /><b>Data: </b>" + data);
        }
    }

    public void setFile(WebElement obj, String data) {
        if (obj != null) {
            obj.sendKeys(data);
            globalVariables.commonFunc.logInfo(obj,
                    "<b>Object: </b>" + globalVariables.commonFunc.getObjectDisplayName(obj)
                            + "<br /><b>Action: </b>Written <br /><b>Data: </b>" + data);
        }
    }

    public void setTextBoxValuePassword(WebElement obj, String data) {
        if (obj != null) {
            obj.clear();
            obj.sendKeys(Keys.HOME);
            obj.sendKeys(data);
            globalVariables.commonFunc.logInfo(obj,
                    "<b>Object: </b>" + globalVariables.commonFunc.getObjectDisplayName(obj)
                            + "<br /><b>Action: </b>Written <br /><b>Data: </b>"
                            + data.substring(0, 1) + "******" + data.substring(data.length() - 1));
        }
    }

    public String getText(WebElement obj) {
        return obj.getText();
    }



    //***********************************************************
    //*************DROPDOWN FUNCTIONS************************
    //***********************************************************

    public String getDropDownValue(WebElement obj) {
        if (obj != null) {
            Select drpLARshow = new Select(obj);
            return getText(drpLARshow.getFirstSelectedOption());
        } else
            return null;
    }

    public void setDropDownValue(WebElement obj, String data) {
        if (obj != null) {
            Select dropDownObj = new Select(obj);
            dropDownObj.selectByVisibleText(data);
            int nextLineChar = globalVariables.commonFunc.findElementWithParent(obj, By.xpath("./..")).getText().indexOf("\n");
            String ObjName = getText(globalVariables.commonFunc.findElementWithParent(obj, By.xpath("./..")));
            if (nextLineChar > 0)
                ObjName = ObjName.substring(0, globalVariables.commonFunc.findElementWithParent(obj, By.xpath("./..")).getText().indexOf("\n"));
            globalVariables.commonFunc.logInfo(obj,
                    "<b>Object: </b>" + ObjName + "<br /><b>Action: </b> Selection<br /><b>Data: </b>" + data);
        }
    }

    public void setDropDownValueByLocator(By locator, String data) {
        WebElement obj = globalVariables.commonFunc.findElement(locator);
        if (obj != null) {
            Select dropDownObj = new Select(obj);
            dropDownObj.selectByVisibleText(data);
            obj = globalVariables.commonFunc.findElement(locator);
            int nextLineChar = globalVariables.commonFunc.findElementWithParent(obj, By.xpath("./..")).getText().indexOf("\n");
            String ObjName = getText(globalVariables.commonFunc.findElementWithParent(obj, By.xpath("./..")));
            if (nextLineChar > 0)
                ObjName = ObjName.substring(0, globalVariables.commonFunc.findElementWithParent(obj, By.xpath("./..")).getText().indexOf("\n"));
            globalVariables.commonFunc.logInfo(obj,
                    "<b>Object: </b>" + ObjName + "<br /><b>Action: </b> Selection<br /><b>Data: </b>" + data);
        }
    }

    //***********************************************************
    //*************Color Palette ************************
    //***********************************************************
    public String getDropdownColor(WebElement obj) {
        if (obj != null) {
            Select drpshow = new Select(obj);
            return getDropdownColor(drpshow.getFirstSelectedOption());
        } else
            return null;
    }

    //***********************************************************
    //*************CHECKBOX FUNCTIONS************************
    //***********************************************************

    public void setCheckBox(WebElement obj, boolean data) {
        if (obj != null) {
            if (obj.getAttribute("checked") == null) {
                if (data) {
                    click(obj);
                    globalVariables.commonFunc.logInfo(obj,
                            "<b>Object: </b>" + globalVariables.commonFunc.getObjectDisplayName(obj)
                                    + "<br /><b>Action:</b> Check/unCheck <br /><b>Data: </b> checked");
                } else {
                    globalVariables.commonFunc.logInfo(obj,
                            "<b>Object: </b>" + globalVariables.commonFunc.getObjectDisplayName(obj)
                                    + "<br /><b>Action:</b> Check/unCheck <br /><b>Data: </b> Checkbox already un-checked");
                }
            } else {
                if (!data) {
                    click(obj);
                    globalVariables.commonFunc.logInfo(obj,
                            "<b>Object: </b>" + globalVariables.commonFunc.getObjectDisplayName(obj)
                                    + "<br /><b>Action:</b> Check/unCheck <br /><b>Data: </b> un-checked");
                } else {
                    globalVariables.commonFunc.logInfo(obj,
                            "<b>Object: </b>" + globalVariables.commonFunc.getObjectDisplayName(obj)
                                    + "<br /><b>Action:</b> Check/unCheck <br /><b>Data: </b> Checkbox already checked");
                }
            }
        }
    }


    //***********************************************************
    //*************MOUSE FUNCTIONS************************
    //***********************************************************

    public void mouseHover(WebElement obj) {
        Actions action = new Actions(globalVariables.driver);
        action.moveToElement(obj).build().perform();
    }

    public void scrollElementIntoView(WebElement element) {
        try {
            JavascriptExecutor jse = (JavascriptExecutor) globalVariables.driver;
            
            // Simple scroll into view with offset
            jse.executeScript(
                "arguments[0].scrollIntoView({block: 'center', behavior: 'smooth'});",
                element
            );
            
            // Wait for scroll to complete
            Thread.sleep(1000);
            
        } catch (Exception e) {
            System.out.println("Error in scrollElementIntoView: " + e.getMessage());
        }
    }

    //***********************************************************
    //*********************HELPER FUNCTIONS**************************
    //***********************************************************
    public void click(WebElement obj) {
        if (obj != null) {
            globalVariables.commonFunc.logInfo(obj,
                    "<b>Object: </b>" + globalVariables.commonFunc.getObjectDisplayName(obj)
                            + "<br /><b>Action: </b> Click");
            JavascriptExecutor jse = (JavascriptExecutor) globalVariables.driver;
            jse.executeScript("arguments[0].scrollIntoView()", obj);
            if (obj.isEnabled()) {
                try {
                    jse.executeScript("arguments[0].click()", obj);

                } catch (Exception e) {
                    try {
                        click(obj);
                    } catch (Exception ex) {
                        globalVariables.commonFunc.logInfo(null, ex.getMessage());
                    }
                }
            } else {
                globalVariables.commonFunc.logWarning(obj, "<b>Object: </b>" + globalVariables.commonFunc.getObjectDisplayName(obj)
                        + "<br /> is disabled");
            }
        }
    }

    public boolean getHTML5ObjValidity(WebElement obj) {
        Boolean is_valid = true;
        if (obj != null) {
            JavascriptExecutor js = (JavascriptExecutor) globalVariables.driver;
            is_valid = (Boolean) js.executeScript("return arguments[0].checkValidity();", obj);
        }
        return is_valid;
    }

    public String getHTML5ObjValidationMessage(WebElement obj) {
        if (obj != null) {
            JavascriptExecutor jse = (JavascriptExecutor) globalVariables.driver;
            String message = (String) jse.executeScript("return arguments[0].validationMessage;", obj);
            return message;
        } else
            return null;
    }

    public String getObjCssValue(String obj, String Value) {
        if (obj != null) {
            JavascriptExecutor jse = (JavascriptExecutor) globalVariables.driver;
            return ((String) jse.executeScript("return $(\"" + obj + "\").css('" + Value + "')", obj));
        } else
            return null;
    }

    public void refreshPage() {
        globalVariables.driver.navigate().refresh();
        globalVariables.commonFunc.logInfo(null,
                "<b>Action: </b>Page Refreshed<br /><b>Data: </b>" + globalVariables.driver.getCurrentUrl());
    }

    public void previousPage() {
        globalVariables.driver.navigate().back();
        globalVariables.commonFunc.logInfo(null,
                "<b>Action: </b>Page Refreshed<br /><b>Data: </b>" + globalVariables.driver.getCurrentUrl());
    }

    public String getAttribute(WebElement obj, String attribute) {
        if (obj != null) {
            return obj.getAttribute(attribute);
        } else
            return null;
    }

    public void acceptAlert() {
        new WebDriverWait(globalVariables.driver, globalVariables.objTimeout)
//                .ignoring(NoAlertPresentException.class)
                .until(ExpectedConditions.alertIsPresent());
        globalVariables.driver.switchTo().alert().accept();
    }

    public void dismissAlert() {
        globalVariables.driver.switchTo().alert().dismiss();
    }

    public void switchHandles() {
        Set handles = globalVariables.driver.getWindowHandles();
    }

    public void save() {
        WebElement saveBtn = globalVariables.commonFunc.findElement(By.xpath("//button[contains(@title,'Save')]"));
        click(saveBtn);
    }

    public void done() {
        WebElement doneBtn = globalVariables.commonFunc.findElement(By.id("btnDone"));
        click(doneBtn);
    }

    public void preview() {
        WebElement btnPreview = globalVariables.commonFunc.findElement(By.id("btnPreview"));
        click(btnPreview);
    }

    public void reset() {
        WebElement btnReset = globalVariables.commonFunc.findElement(By.id("btnReset"));
        click(btnReset);
    }

    public void cancel() {
        WebElement btnCancel = globalVariables.commonFunc.findElement(By.id("btnCancel"));
        click(btnCancel);
    }

    public void next() {
        WebElement btnNext = globalVariables.commonFunc.findElement(By.xpath(".//button[@title='Next']"));
        click(btnNext);
    }

    public void previous() {
        WebElement btnPrevious = globalVariables.commonFunc.findElement(By.xpath(".//button[@title='Previous']"));
        click(btnPrevious);
    }

    public void importButton() {
        WebElement btnImport = globalVariables.commonFunc.findElement(By.xpath(".//button[normalize-space()='Import']"));
        click(btnImport);
    }

    public String getFile(String relativePath) {
        return new File(relativePath).getAbsolutePath();
    }

    public void RobotUpload(String AbsoluteFilePath) {
        try {
        Robot robot = new Robot();
        robot.setAutoDelay(3000);

        StringSelection selection = new StringSelection(AbsoluteFilePath);
        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection,null);

        robot.setAutoDelay(3000);

        robot.keyPress(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_V); robot.keyRelease(KeyEvent.VK_CONTROL);
        robot.keyRelease(KeyEvent.VK_V);

        robot.setAutoDelay(3000);

        robot.keyPress(KeyEvent.VK_ENTER);
        robot.keyRelease(KeyEvent.VK_ENTER);
        }catch (AWTException e){
            System.out.println("Error Occured While Uploading File");
        }
    }

    public void SetElementAttributes(WebElement element, String AttributeName, String AttributeValue) {
        switch (AttributeName.toLowerCase()) {
            case "name":
                JavascriptExecutor jse0 = (JavascriptExecutor) globalVariables.driver;
                jse0.executeScript("arguments[0].setAttribute('name','" + AttributeValue + "')", element);
                break;
            case "id":
                JavascriptExecutor jse1 = (JavascriptExecutor) globalVariables.driver;
                jse1.executeScript("arguments[0].setAttribute('id','" + AttributeValue + "')", element);
                break;
        }
    }

    public void OpenDownloadsPage() {
        try {
            Robot bot = new Robot();
            bot.keyPress(KeyEvent.VK_CONTROL);
            bot.keyPress(KeyEvent.VK_J);
            bot.keyRelease(KeyEvent.VK_CONTROL);
            bot.keyRelease(KeyEvent.VK_J);
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        } catch (AWTException e) {
            e.printStackTrace();
        }
    }
    public void switchToNextTab() {
        ArrayList<String> tab = new ArrayList<>(globalVariables.driver.getWindowHandles());
        if(tab.size()>=1)
        globalVariables.driver.switchTo().window(tab.get(1));
    }

    public void closeAndSwitchToNextTab() {
        globalVariables.driver.close();
        ArrayList<String> tab = new ArrayList<>(globalVariables.driver.getWindowHandles());
        globalVariables.driver.switchTo().window(tab.get(1));
    }

    public void switchToPreviousTab() {
        ArrayList<String> tab = new ArrayList<>(globalVariables.driver.getWindowHandles());
        globalVariables.driver.switchTo().window(tab.get(0));
    }

    public void closeTabAndReturn() {
        globalVariables.driver.close();
        ArrayList<String> tab = new ArrayList<>(globalVariables.driver.getWindowHandles());
        if(tab.size()>=1)
        globalVariables.driver.switchTo().window(tab.get(0));
    }

    public void switchToPreviousTabAndClose() {
        ArrayList<String> tab = new ArrayList<>(globalVariables.driver.getWindowHandles());
        globalVariables.driver.switchTo().window(tab.get(1));
        globalVariables.driver.close();
    }

    public void waitInMiliSeconds(int TimeoutInMillis){
        try {
            Thread.sleep(TimeoutInMillis);
        }
        catch (Exception e){

        }
    }

    public void typeTextSlowly(WebElement element, String text) {
        try {
            if (element != null && element.isDisplayed()) {
                element.click(); // Focus on element
                element.clear();
                element.sendKeys(Keys.HOME);

                for (char c : text.toCharArray()) {
                    element.sendKeys(String.valueOf(c));
                    // Random delay between 100-300ms between keystrokes
                    Thread.sleep((long) (Math.random() * 200) + 100);
                }
                
                globalVariables.commonFunc.logInfo(element,
                    "<b>Object: </b>" + globalVariables.commonFunc.getObjectDisplayName(element)
                    + "<br /><b>Action: </b>Typed text slowly <br /><b>Data: </b>" + text);
            }
        } catch (Exception e) {
            System.out.println("Error in typeTextSlowly: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void replaceExistingText(WebElement obj, String newText) {
        if (obj != null) {
            try {
                // Click and move to end
                obj.click();
                obj.sendKeys(Keys.PAGE_DOWN);
                waitInMiliSeconds(100); // Wait for cursor to move
                
                // Get existing text length before adding new text
                String existingText = obj.getText();
                int existingLength = existingText.length();
                
                // Add the new text at the end
                obj.sendKeys(newText);
                waitInMiliSeconds(100); // Wait for text to be added
                
                // Move cursor to the start of the newly added text
                for (int i = 0; i < newText.length(); i++) {
                    obj.sendKeys(Keys.ARROW_LEFT);
                    Thread.sleep(10);
                }
                
                // Now remove the original text by backspacing
                for (int i = 0; i < existingLength; i++) {
                    obj.sendKeys(Keys.BACK_SPACE);
                    Thread.sleep(10);
                }
                
                globalVariables.commonFunc.logInfo(obj,
                        "<b>Object: </b>" + globalVariables.commonFunc.getObjectDisplayName(obj)
                                + "<br /><b>Action: </b>Replaced text <br /><b>Old Text: </b>" + existingText 
                                + "<br /><b>New Text: </b>" + newText);
            } catch (InterruptedException e) {
                System.out.println("Error in replaceExistingText: " + e.getMessage());
            }
        }
    }

    public void waitForElementToBeClickable(WebElement element) {
        try {
            WebDriverWait wait = new WebDriverWait(globalVariables.driver, globalVariables.objTimeout);
            wait.until(ExpectedConditions.elementToBeClickable(element));
        } catch (Exception e) {
            System.out.println("Error waiting for element to be clickable: " + e.getMessage());
            e.printStackTrace();
        }
    }

}