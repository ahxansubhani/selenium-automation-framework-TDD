package Controller;

import Services.*;
import org.apache.log4j.PropertyConfigurator;
import org.apache.logging.log4j.LogManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.testng.IHookCallBack;
import org.testng.ITestContext;
import org.testng.ITestResult;
import org.testng.annotations.*;
import org.testng.asserts.SoftAssert;
import org.testng.internal.TestResult;

import java.util.concurrent.TimeUnit;

@Listeners(Listener.class)
public class BaseController implements org.testng.IHookable{

    protected volatile GlobalVariables globalVariables;
    private static final int MAX_RETRY_COUNT = 3;

    public BaseController(){
    }

    @BeforeSuite()
    public void Starter(ITestContext context) {     //Starter starts the browser on which testing is to be conducted
        globalVariables=GlobalVariablesManager.objectCreationMethod().getGlobalVariable();
        String log4jConfPath = System.getProperty("user.dir") + "/log4j2.properties";
        PropertyConfigurator.configure(log4jConfPath);
        System.out.println(java.lang.Thread.currentThread());
        System.out.println(java.lang.Thread.activeCount());
        globalVariables.suiteName=context.getSuite().getName();
        
        // Initialize browser with retry logic
        initializeBrowserWithRetry();
    }
    
    private void initializeBrowserWithRetry() {
        int retryCount = 0;
        boolean initialized = false;
        
        while (!initialized && retryCount < MAX_RETRY_COUNT) {
            try {
                // If browser previously failed to initialize, try to close any existing sessions
                if (retryCount > 0 && globalVariables.driver != null) {
                    try {
                        globalVariables.driver.quit();
                    } catch (Exception e) {
                        System.out.println("Error closing previous browser session: " + e.getMessage());
                    }
                    
                    // Wait before retry
                    try {
                        Thread.sleep(5000);
                    } catch (InterruptedException ie) {
                        Thread.currentThread().interrupt();
                    }
                }
                
                // Re-initialize browser
                globalVariables.setBrowser();
                
                // Test connection by loading a simple URL
                globalVariables.driver.manage().timeouts().pageLoadTimeout(60, TimeUnit.SECONDS);
                globalVariables.driver.get("about:blank");
                
                // If we get here, initialization was successful
                initialized = true;
                System.out.println("Browser initialized successfully" + (retryCount > 0 ? " after " + retryCount + " retries" : ""));

                if (GlobalVariablesManager.logEnvironment()) {
                    globalVariables.extentManager.reportEnvironment(globalVariables);
                }
                
            } catch (WebDriverException e) {
                retryCount++;
                System.out.println("Browser initialization failed (attempt " + retryCount + "): " + e.getMessage());
                
                if (retryCount >= MAX_RETRY_COUNT) {
                    System.out.println("Failed to initialize browser after " + MAX_RETRY_COUNT + " attempts");
                    throw e; // Re-throw after max retries
                }
            }
        }
    }

    @BeforeTest()
    public void testStarter(ITestContext testContext){
        globalVariables=GlobalVariablesManager.objectCreationMethod().getGlobalVariable();
        globalVariables.testName=testContext.getName();
    }

    @AfterSuite()
    public void Closer() throws Exception {//kills browser after batch execution is complete
        if (globalVariables.driver != null) {
            try {
                globalVariables.driver.close();
            } catch (Exception e) {
                globalVariables.commonFunc.logInfo(null, "Exception when closing driver: " + e.getMessage());
            }
            
            try {
                globalVariables.driver.quit();
            } catch (Exception e) {
                globalVariables.commonFunc.logInfo(null, "Exception when quitting driver: " + e.getMessage());
            }
            
            globalVariables.driver = null;
        }
    }

    public void run(IHookCallBack callBack, ITestResult testResult) {
        //****BEFORE START OF TEST CASE*************
        globalVariables.softAssertion=new SoftAssert();
        if (globalVariables.testSuite==null || !globalVariables.testName.equals(globalVariables.className)) {
            globalVariables.testSuite = globalVariables.extent.createTest(globalVariables.testName);
            globalVariables.className=globalVariables.testName;
        }
        globalVariables.test=globalVariables.testSuite.createNode(testResult.getMethod().getMethodName());
        globalVariables.testTest=globalVariables.test;
        globalVariables.testStep=globalVariables.test;
        globalVariables.testSubStep=globalVariables.test;
        globalVariables.test.assignCategory(globalVariables.testName);
        globalVariables.logger= LogManager.getLogger(testResult.getClass());
        globalVariables.skipFlag=false;
        globalVariables.logger.info(globalVariables.suiteName+" | "+"******************************************************");
        globalVariables.logger.info(globalVariables.suiteName+" | "+"************Starting Test Case: " + testResult.getMethod().getMethodName() + "************");
        globalVariables.logger.info(globalVariables.suiteName+" | "+"******************************************************");
        
        // Run the test
        callBack.runTestMethod(testResult);
        
        //****AFTER TEST CASE*************
        // Check for WebDriver exceptions specifically
        if (testResult.getThrowable() != null) {
            if (testResult.getThrowable() instanceof WebDriverException || 
                (testResult.getThrowable().getCause() != null && 
                 testResult.getThrowable().getCause() instanceof WebDriverException)) {
                
                System.out.println("WebDriver exception detected. Attempting to recover browser session...");
                
                // Reinitialize browser for next test
                try {
                    initializeBrowserWithRetry();
                } catch (Exception e) {
                    System.out.println("Failed to recover browser session: " + e.getMessage());
                }
            }
            
            if (testResult.getThrowable().getCause() != null && 
                !testResult.getThrowable().getCause().getClass().toString().equals("class java.lang.AssertionError")) {
                globalVariables.commonFunc.logError(testResult,"");
            }
        }
        
        if (globalVariables.skipFlag){
            testResult.setStatus(TestResult.SKIP);
        }
        
        globalVariables.extentManager.GetExtent().flush();
        globalVariables.softAssertion.assertAll();
    }
}
