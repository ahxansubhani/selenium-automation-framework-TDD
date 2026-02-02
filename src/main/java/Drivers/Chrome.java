package Drivers;

import Services.GlobalVariables;
import org.apache.commons.exec.OS;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.remote.DesiredCapabilities;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.io.IOException;
import org.json.JSONObject;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class Chrome {
    private WebDriver driver;

    public Chrome(boolean defaultUserProfile) {
        try {
            
            WebDriverManager.chromedriver().setup();
            ChromeOptions chromeOptions = new ChromeOptions();
            
            // Connection timeout settings
            chromeOptions.addArguments("--dns-prefetch-disable");
            chromeOptions.addArguments("--ignore-certificate-errors");
            
            // Basic browser settings with additional stability flags
            chromeOptions.addArguments("--disable-extensions");
            chromeOptions.addArguments("--disable-plugins");
            chromeOptions.addArguments("--disable-infobars");
            chromeOptions.addArguments("--disable-notifications");
            chromeOptions.addArguments("--disable-blink-features=AutomationControlled");
            chromeOptions.addArguments("--no-sandbox");
            chromeOptions.addArguments("--disable-dev-shm-usage");
            chromeOptions.addArguments("--disable-gpu");
            
            // Disable the "Chrome is being controlled by automated software" banner
            chromeOptions.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
            chromeOptions.setExperimentalOption("useAutomationExtension", false);
            
            // Stability settings
            Map<String, Object> prefs = new HashMap<String, Object>();
            prefs.put("credentials_enable_service", false);
            prefs.put("profile.password_manager_enabled", false);
            prefs.put("safebrowsing.enabled", true);
            prefs.put("profile.default_content_settings.popups", 0);
            prefs.put("page.customHeaders.Connection", "keep-alive");
            
            // Set download settings
            String defaultDownloadDir = System.getProperty("user.home") + File.separator + "Downloads";
            prefs.put("download.default_directory", defaultDownloadDir);
            prefs.put("download.prompt_for_download", false);
            prefs.put("download.directory_upgrade", true);
            
            chromeOptions.setExperimentalOption("prefs", prefs);
            
            if (defaultUserProfile) {
                String userHome = System.getProperty("user.home");
                String chromeUserDataDir = userHome + "\\AppData\\Local\\Google\\Chrome\\User Data";
                
                File userDataDir = new File(chromeUserDataDir);
                if (userDataDir.exists()) {
                    chromeOptions.addArguments("--user-data-dir=" + chromeUserDataDir);
                    chromeOptions.addArguments("--profile-directory=Profile 1");
                }
            } else {
                chromeOptions.addArguments("--incognito");
            }
            
            chromeOptions.addArguments("start-maximized");
            
            // Create driver with extended timeout settings
            System.setProperty("webdriver.chrome.silentOutput", "true");
            driver = new ChromeDriver(chromeOptions);
            
            // Set increased timeouts for better stability
            driver.manage().timeouts().pageLoadTimeout(120, TimeUnit.SECONDS);
            driver.manage().timeouts().setScriptTimeout(120, TimeUnit.SECONDS);
            
        } catch (Exception e) {
            System.err.println("Error initializing Chrome driver: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Failed to initialize Chrome driver", e);
        }
    }
    
    private void killExistingChromeBrowsers() {
        try {
            // Different commands based on OS
            String os = System.getProperty("os.name").toLowerCase();
            Process process;
            
            if (os.contains("win")) {
                // Windows
                process = Runtime.getRuntime().exec("taskkill /F /IM chromedriver.exe /T");
                process.waitFor();
                process = Runtime.getRuntime().exec("taskkill /F /IM chrome.exe /T");
                process.waitFor();
            } else if (os.contains("mac")) {
                // macOS
                process = Runtime.getRuntime().exec("pkill -f \"chromedriver\"");
                process.waitFor();
                process = Runtime.getRuntime().exec("pkill -f \"Google Chrome\"");
                process.waitFor();
            } else if (os.contains("nix") || os.contains("nux")) {
                // Linux
                process = Runtime.getRuntime().exec("pkill chromedriver");
                process.waitFor();
                process = Runtime.getRuntime().exec("pkill chrome");
                process.waitFor();
            }
        } catch (IOException | InterruptedException e) {
            System.out.println("Warning: Failed to kill existing Chrome processes: " + e.getMessage());
            // Don't throw here - it's okay if we can't kill the processes
        }
    }
    
    public WebDriver chromeDriver() {
        return this.driver;
    }
    
    public void quit() {
        try {
            if (driver != null) {
                driver.quit();
            }
        } catch (Exception e) {
            System.err.println("Error quitting Chrome driver: " + e.getMessage());
        } finally {
            killExistingChromeBrowsers();
        }
    }
}
