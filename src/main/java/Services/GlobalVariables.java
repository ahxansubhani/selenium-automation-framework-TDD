package Services;

import Drivers.*;
import Reports.ExtentManager;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.asserts.SoftAssert;
import java.io.FileInputStream;
import java.util.Properties;
import java.util.concurrent.TimeUnit;

public class
GlobalVariables {
    public WebDriver driver;
    public ExtentTest test;
    public ExtentTest testSuite;
    public ExtentTest testTest;
    public ExtentTest testStep;
    public ExtentTest testSubStep;
    public ExtentReports extent;
    public String className;
    public static volatile ExtentManager extentManager;
    public SoftAssert softAssertion;
    public static Logger logger;
    public final String logLevel;
    public CommonFunc commonFunc;
    public String environment=null;
    public String testName;
    public static Boolean UseDefaultUserProfile=false;
    public String browser;
    public boolean skipFlag=false;
    public static String platform=null;
    public int objTimeout=30;
    public String suiteName=null;
    public String URL;
    public String username=null;
    public String password=null;

    public GlobalVariables(ExtentManager extentManager2) {

        commonFunc = new CommonFunc(this);
        Properties properties = new Properties();
        try {
            FileInputStream objfile = new FileInputStream(System.getProperty("user.dir") + "\\application.properties");
            properties.load(objfile);
        }
        catch (Exception e){
            System.out.println("Exception - Trying to read application.properties file, GlobalVariables.Java|GlobalVariables");
        }
        automationVariablesUpdate(properties);
        systemVariablesUpdate(properties);

        logLevel= properties.getProperty("logLevel");
        if (environment==null) {
            environment = properties.getProperty("Environment");
        }
        if (platform==null){
            platform= properties.getProperty("platform");
        }
        if (username==null){
            username= properties.getProperty("USERNAME");
        }
        if(password==null){
            password= properties.getProperty("PASSWORD");
        }
        if (environment.equals("DEV")){
            URL = "Dev URL Here";
        }
        else if (environment.equals("QA")) {
            URL = "QA URL Here";

        }
        else if (environment.equals("PRODUCTION")) {
            URL = properties.getProperty("URL");

        }
        else
            System.out.println("FAILED: ENVIRONMENT");

        extentManager=extentManager2;
        extent=extentManager.GetExtent();
    }

    public ExtentTest getTest(){
        return test;
    }


    private void systemVariablesUpdate(Properties obj){
        if (System.getProperty("browser") != null) {
            browser = System.getProperty("browser");
        } else {
            browser = obj.getProperty("browser");
        }
        environment = System.getProperty("Environment");
        if (System.getProperty("platform")!=null)
            platform = System.getProperty("platform");
    }

    private void automationVariablesUpdate(Properties obj){

        if (System.getProperty("UseDefaultUserProfile")!=null) {
            UseDefaultUserProfile = Boolean.valueOf(System.getProperty("UseDefaultUserProfile"));
        }else
        {
            UseDefaultUserProfile= Boolean.valueOf(obj.getProperty("UseDefaultUserProfile"));
        }
    }

    public void setBrowser(){
        if (this.browser == null) {
            this.browser = "chrome"; // Default browser
        }
        
        switch (this.browser.toLowerCase()) {
            case "chrome":
                System.out.println("Setting up Chrome browser with default user profile: " + UseDefaultUserProfile);
                Chrome chromeHandler = new Chrome(UseDefaultUserProfile);
                driver = chromeHandler.chromeDriver();
                break;
            default:
                System.out.println("Unrecognized browser: " + this.browser + ". Using Chrome instead.");
                Chrome defaultChromeHandler = new Chrome(UseDefaultUserProfile);
                driver = defaultChromeHandler.chromeDriver();
                break;
        }
        this.driver=driver;
        driver.manage().timeouts().implicitlyWait(this.objTimeout, TimeUnit.SECONDS);
    }
}
