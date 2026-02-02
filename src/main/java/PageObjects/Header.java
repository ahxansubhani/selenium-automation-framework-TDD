package PageObjects;
import Services.Action;
import Services.GlobalVariables;
import Services.Verification;
import org.json.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class Header {
    private GlobalVariables globalVariables;
    private final Action action;
    private final Verification verification;

    public static final class Locators {
            public static final By HAMBURGER = By.xpath("//a[@title='Navigator']");
            public static final By LOGO = By.xpath("//a[@title='Oracle Logo Home']");
            public static final By PAYABLES = By.xpath("//div[@title='Payables']//div[1]");
            public static final By INVOICES = By.xpath("//span[normalize-space()='Invoices']");
    }

    public Header(GlobalVariables gv) {
        globalVariables = gv;
        action = new Action(globalVariables);
        verification = new Verification(globalVariables);
    }

    public Boolean IsAt(){
        WebElement pageHeading = globalVariables.commonFunc.findElement(Locators.LOGO);
        if (pageHeading != null){
            return true;
        }
        return false;
    }
    public void navigateToPage(JSONObject jsonObject) {
        String navigateToPage = jsonObject.optString("NavigateToPage", "null");
        globalVariables.logger.info("Navigate to Page: " + navigateToPage);
        action.click(globalVariables.commonFunc.findElement(Locators.HAMBURGER));
        action.waitInMiliSeconds(2000);
        switch (navigateToPage) {
            case "Invoices":
                action.click(globalVariables.commonFunc.findElement(Locators.PAYABLES));
                action.waitInMiliSeconds(500);
                action.click(globalVariables.commonFunc.findElement(Locators.INVOICES));
                break;
            default:
                break;
        }
    }
}
    
