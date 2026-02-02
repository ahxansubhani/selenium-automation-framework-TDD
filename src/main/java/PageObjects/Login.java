package PageObjects;
import Services.Action;
import Services.GlobalVariables;
import Services.Verification;
import org.json.JSONArray;
import org.json.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

public class Login {
    private GlobalVariables globalVariables;
    private final Action action;
    private final Verification verification;

    public static final class Locators {
        public static final By USERNAME = By.xpath("//input[@id='idcs-signin-basic-signin-form-username']");
        public static final By PASSWORD = By.xpath("//oj-input-password[@id='idcs-signin-basic-signin-form-password']//input[@type='password']");
        public static final By SIGN_IN_BUTTON = By.xpath("//oj-button[@id='idcs-signin-basic-signin-form-submit']//div[@class='oj-button-label']");
        public static final By LOGO = By.xpath("//img[@id='idcs-app-shell-branding-logo']");
    }

    public Login(GlobalVariables gv) {
        globalVariables = gv;
        action = new Action(globalVariables);
        verification = new Verification(globalVariables);
    }

    public Boolean IsAt(){
        globalVariables.commonFunc.getUrl(globalVariables.URL);
        WebElement pageHeading = globalVariables.commonFunc.findElement(Locators.LOGO);
        if (pageHeading != null){
            return true;
        }
        return false;
    }
    public void login(){
        globalVariables.logger.info("Perform Sign In");
        action.setTextBoxValue(globalVariables.commonFunc.findElement(Locators.USERNAME), globalVariables.username);
        action.setTextBoxValuePassword(globalVariables.commonFunc.findElement(Locators.PASSWORD), globalVariables.password);
        action.click(globalVariables.commonFunc.findElement(Locators.SIGN_IN_BUTTON));
    }
}
    
