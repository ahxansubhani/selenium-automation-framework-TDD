package PageObjects;
import Services.Action;
import Services.GlobalVariables;
import Services.Verification;
import org.json.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.HashMap;
import java.util.Map;

public class Invoices {
    private GlobalVariables globalVariables;
    private final Action action;
    private final Verification verification;

    public static final String INVOICE_LINE_COL_TYPE = "Type";
    public static final String INVOICE_LINE_COL_AMOUNT = "Amount";
    public static final String INVOICE_LINE_COL_DISTRIBUTION_SET = "Distribution Set";
    public static final String INVOICE_LINE_COL_DISTRIBUTION_COMBINATION_ID = "Distribution Combination ID";
    public static final String INVOICE_LINE_COL_ACCOUNTING_DATE = "Accounting Date";
    public static final String INVOICE_LINE_COL_PRORATE_ACROSS_ALL_ITEM_LINES = "Prorate Across All Item Lines";
    public static final String INVOICE_LINE_COL_BUDGET_DATE = "Budget Date";
    public static final String INVOICE_LINE_COL_DESCRIPTION = "Description";
    public static final String INVOICE_LINE_COL_TAX_CLASSIFICATION = "Tax Classification";
    public static final String INVOICE_LINE_COL_SHIP_TO_LOCATION = "Ship-to Location";
    public static final String INVOICE_LINE_COL_PO_NUMBER = "Number";
    public static final String INVOICE_LINE_COL_LINE = "Line";
    public static final String INVOICE_LINE_COL_SCHEDULE = "Schedule";
    public static final String INVOICE_LINE_COL_TRACK_AS_ASSET = "Track as Asset";
    public static final String INVOICE_LINE_COL_PROJECT_NUMBER = "Project Number";

    private static final String CONTROL_INPUT = "input";
    private static final String CONTROL_SELECT = "select";
    private static final String CONTROL_CHECKBOX = "checkbox";

    public static final class Locators {
        public static final class INVOICES {
            public static final By TASK_BUTTON = By.xpath("//img[@title='Tasks']");
            public static final By INVOICE_HEADER = By.xpath("//h1[normalize-space()='Invoices']");
            public static final By CREATE_INVOICE_BUTTON = By.xpath("//a[normalize-space()='Create Invoice']");
        }
        public static final class CREATE_INVOICE {
            public static final By PAGE_HEADER = By.xpath("//h1[normalize-space()='Create Invoice:']");

            public static final By IDENTIFYING_PO = By.xpath("//label[normalize-space()='Identifying PO']/parent::td//following-sibling::td//input");
            public static final By BUSINESS_UNIT = By.xpath("//label[normalize-space()='Business Unit']/parent::td//following-sibling::td//input");
            public static final By SUPPLIER = By.xpath("//label[normalize-space()='Supplier']/parent::td//following-sibling::td//input");
            public static final By SUPPLIER_SITE = By.xpath("//label[normalize-space()='Supplier Site']/parent::td//following-sibling::td//input");
            public static final By LEGACY_ENTITY = By.xpath("//label[normalize-space()='Legacy Entity']/parent::td//following-sibling::td//input");
            public static final By INVOICE_GROUP = By.xpath("//label[normalize-space()='Invoice Group']/parent::td//following-sibling::td//input");

            public static final By NUMBER = By.xpath("//label[normalize-space()='Number']/parent::td//following-sibling::td//input");
            public static final By AMOUNT = By.xpath("//label[normalize-space()='Amount']/parent::td//following-sibling::td//input[@aria-label='Amount']");
            public static final By CURRENCY = By.xpath("//label[normalize-space()='Amount']/parent::td//following-sibling::td//select");
            public static final By TYPE = By.xpath("//label[normalize-space()='Type']/parent::td//following-sibling::td//select");
            public static final By DESCRIPTION = By.xpath("//label[normalize-space()='Description']/parent::td//following-sibling::td//textarea");

            public static final By DATE = By.xpath("//label[normalize-space()='Date']/parent::td//following-sibling::td//input[@aria-label='Date']");
            public static final By PAYMENT_TERMS = By.xpath("//label[normalize-space()='Payment Terms']/parent::td//following-sibling::td//input");
            public static final By TERMS_DATE = By.xpath("//label[normalize-space()='Terms Date']/parent::td//following-sibling::td//input[@aria-label='Terms Date']");
            public static final By REQUESTER = By.xpath("//label[normalize-space()='Requester']/parent::td//following-sibling::td//input");

            public static final By EXPAND_LINES = By.xpath("//a[@title='Expand Lines']");
            public static final By COLLAPSE_LINES = By.xpath("//a[@title='Collapse Lines']");
            public static final By SAVE_BUTTON = By.xpath("//span[normalize-space()='Save']");
        }

        public static final class INVOICE_LINES_TABLE {
            public static final By TABLE = By.xpath("//table[@summary='Invoice Lines']");
            public static By rowByIndex(int rowIndex) {
                return By.xpath("//table[@summary='Invoice Lines']/tbody/tr[@_afrrk='" + rowIndex + "']");
            }
        }
    }

    private static final Map<String, String> INVOICE_LINE_COLUMN_XPATH = new HashMap<>();
    private static final Map<String, String> INVOICE_LINE_COLUMN_CONTROL_TYPE = new HashMap<>();

    static {
        INVOICE_LINE_COLUMN_XPATH.put(INVOICE_LINE_COL_TYPE, ".//td[3]//select");
        INVOICE_LINE_COLUMN_CONTROL_TYPE.put(INVOICE_LINE_COL_TYPE, CONTROL_SELECT);

        INVOICE_LINE_COLUMN_XPATH.put(INVOICE_LINE_COL_AMOUNT, ".//td[4]//input");
        INVOICE_LINE_COLUMN_CONTROL_TYPE.put(INVOICE_LINE_COL_AMOUNT, CONTROL_INPUT);

        INVOICE_LINE_COLUMN_XPATH.put(INVOICE_LINE_COL_DISTRIBUTION_SET, ".//td[5]//input[@aria-label='Distribution Set']");
        INVOICE_LINE_COLUMN_CONTROL_TYPE.put(INVOICE_LINE_COL_DISTRIBUTION_SET, CONTROL_INPUT);

        INVOICE_LINE_COLUMN_XPATH.put(INVOICE_LINE_COL_DISTRIBUTION_COMBINATION_ID, ".//td[5]//input[@aria-label='Distribution Combination ID']");
        INVOICE_LINE_COLUMN_CONTROL_TYPE.put(INVOICE_LINE_COL_DISTRIBUTION_COMBINATION_ID, CONTROL_INPUT);

        INVOICE_LINE_COLUMN_XPATH.put(INVOICE_LINE_COL_ACCOUNTING_DATE, ".//td[5]//input[@aria-label='Accounting Date']");
        INVOICE_LINE_COLUMN_CONTROL_TYPE.put(INVOICE_LINE_COL_ACCOUNTING_DATE, CONTROL_INPUT);

        INVOICE_LINE_COLUMN_XPATH.put(INVOICE_LINE_COL_PRORATE_ACROSS_ALL_ITEM_LINES, ".//td[5]//div//table//tbody//tr//td[4]//input[@type='checkbox']");
        INVOICE_LINE_COLUMN_CONTROL_TYPE.put(INVOICE_LINE_COL_PRORATE_ACROSS_ALL_ITEM_LINES, CONTROL_CHECKBOX);

        INVOICE_LINE_COLUMN_XPATH.put(INVOICE_LINE_COL_BUDGET_DATE, ".//td[5]//input[@aria-label='Budget Date']");
        INVOICE_LINE_COLUMN_CONTROL_TYPE.put(INVOICE_LINE_COL_BUDGET_DATE, CONTROL_INPUT);

        INVOICE_LINE_COLUMN_XPATH.put(INVOICE_LINE_COL_DESCRIPTION, ".//td[5]//div//table//tbody//tr//td[7]//input");
        INVOICE_LINE_COLUMN_CONTROL_TYPE.put(INVOICE_LINE_COL_DESCRIPTION, CONTROL_INPUT);

        INVOICE_LINE_COLUMN_XPATH.put(INVOICE_LINE_COL_TAX_CLASSIFICATION, ".//td[5]//input[@aria-label='Tax Classification']");
        INVOICE_LINE_COLUMN_CONTROL_TYPE.put(INVOICE_LINE_COL_TAX_CLASSIFICATION, CONTROL_INPUT);

        INVOICE_LINE_COLUMN_XPATH.put(INVOICE_LINE_COL_SHIP_TO_LOCATION, ".//td[5]//input[@aria-label='Ship-to Location']");
        INVOICE_LINE_COLUMN_CONTROL_TYPE.put(INVOICE_LINE_COL_SHIP_TO_LOCATION, CONTROL_INPUT);

        INVOICE_LINE_COLUMN_XPATH.put(INVOICE_LINE_COL_PO_NUMBER, ".//td[5]//div//table//tbody//tr//td[10]//input[@aria-label='Number']");
        INVOICE_LINE_COLUMN_CONTROL_TYPE.put(INVOICE_LINE_COL_PO_NUMBER, CONTROL_INPUT);

        INVOICE_LINE_COLUMN_XPATH.put(INVOICE_LINE_COL_LINE, ".//td[5]//input[@aria-label='Line']");
        INVOICE_LINE_COLUMN_CONTROL_TYPE.put(INVOICE_LINE_COL_LINE, CONTROL_INPUT);

        INVOICE_LINE_COLUMN_XPATH.put(INVOICE_LINE_COL_SCHEDULE, ".//td[5]//input[@aria-label='Schedule']");
        INVOICE_LINE_COLUMN_CONTROL_TYPE.put(INVOICE_LINE_COL_SCHEDULE, CONTROL_INPUT);

        INVOICE_LINE_COLUMN_XPATH.put(INVOICE_LINE_COL_TRACK_AS_ASSET, ".//td[5]//div//table//tbody//tr//td[13]//input[@type='checkbox']");
        INVOICE_LINE_COLUMN_CONTROL_TYPE.put(INVOICE_LINE_COL_TRACK_AS_ASSET, CONTROL_CHECKBOX);

        INVOICE_LINE_COLUMN_XPATH.put(INVOICE_LINE_COL_PROJECT_NUMBER, ".//td[5]//input[@aria-label='Project Number']");
        INVOICE_LINE_COLUMN_CONTROL_TYPE.put(INVOICE_LINE_COL_PROJECT_NUMBER, CONTROL_INPUT);
    }

    public Invoices(GlobalVariables gv) {
        globalVariables = gv;
        action = new Action(globalVariables);
        verification = new Verification(globalVariables);
    }

    public Boolean IsAtInvoicesPage(){
        WebElement pageHeading = globalVariables.commonFunc.findElement(Locators.INVOICES.INVOICE_HEADER);
        if (pageHeading != null){
            return true;
        }
        return false;
    }

    public Boolean IsAtCreateInvoicePage(){
        WebElement pageHeading = globalVariables.commonFunc.findElement(Locators.INVOICES.INVOICE_HEADER);
        if (pageHeading != null){
            return true;
        }
        return false;
    }
    
    public void TaskTypeSelect(JSONObject JsonObject){
        globalVariables.logger.info("Select Task Type");
        action.click(globalVariables.commonFunc.findElement(Locators.INVOICES.TASK_BUTTON));
        String taskType = JsonObject.getString("TaskType");
        switch (taskType) {
            case "Create Invoice":
                action.click(globalVariables.commonFunc.findElement(Locators.INVOICES.CREATE_INVOICE_BUTTON));
                break;
            default:
                break;
        }
    }

    public void createInvoice(JSONObject JsonObject) {
        globalVariables.logger.info("Create Invoice - fill form");
        if (!JsonObject.getString("IdentifyingPO").equals("null"))
            action.setTextBoxValue(globalVariables.commonFunc.findElement(Locators.CREATE_INVOICE.IDENTIFYING_PO), JsonObject.getString("IdentifyingPO"));
            action.setTextBoxValue(globalVariables.commonFunc.findElement(Locators.CREATE_INVOICE.BUSINESS_UNIT), JsonObject.getString("BusinessUnit"));
            action.setTextBoxValue(globalVariables.commonFunc.findElement(Locators.CREATE_INVOICE.SUPPLIER), JsonObject.getString("Supplier"));
            action.setTextBoxValue(globalVariables.commonFunc.findElement(Locators.CREATE_INVOICE.SUPPLIER_SITE), JsonObject.getString("SupplierSite"));
            action.waitInMiliSeconds(5000);
        if (!JsonObject.getString("LegacyEntity").equals("null"))
            action.setTextBoxValue(globalVariables.commonFunc.findElement(Locators.CREATE_INVOICE.LEGACY_ENTITY), JsonObject.getString("LegacyEntity"));
        if (!JsonObject.getString("InvoiceGroup").equals("null"))
            action.setTextBoxValue(globalVariables.commonFunc.findElement(Locators.CREATE_INVOICE.INVOICE_GROUP), JsonObject.getString("InvoiceGroup"));
            action.setTextBoxValue(globalVariables.commonFunc.findElement(Locators.CREATE_INVOICE.NUMBER), JsonObject.getString("Number"));
        if (!JsonObject.getString("Currency").equals("null"))
            action.setDropDownValue(globalVariables.commonFunc.findElement(Locators.CREATE_INVOICE.CURRENCY), JsonObject.getString("Currency"));
        globalVariables.commonFunc.findElement(Locators.CREATE_INVOICE.AMOUNT).isEnabled();
            action.setTextBoxValue(globalVariables.commonFunc.findElement(Locators.CREATE_INVOICE.AMOUNT), JsonObject.getString("Amount"));
        action.waitInMiliSeconds(500);
            action.setDropDownValue(globalVariables.commonFunc.findElement(Locators.CREATE_INVOICE.TYPE), JsonObject.getString("Type"));
        if (!JsonObject.getString("Description").equals("null")) {
            action.waitInMiliSeconds(500);
            action.setTextBoxValue(globalVariables.commonFunc.findElement(Locators.CREATE_INVOICE.DESCRIPTION), JsonObject.getString("Description"));
            }
            action.setTextBoxValue(globalVariables.commonFunc.findElement(Locators.CREATE_INVOICE.DATE), JsonObject.getString("Date"));
            action.setTextBoxValue(globalVariables.commonFunc.findElement(Locators.CREATE_INVOICE.PAYMENT_TERMS), JsonObject.getString("PaymentTerms"));
            action.setTextBoxValue(globalVariables.commonFunc.findElement(Locators.CREATE_INVOICE.TERMS_DATE), JsonObject.getString("TermsDate"));
        if (!JsonObject.getString("Requester").equals("null"))
            action.setTextBoxValue(globalVariables.commonFunc.findElement(Locators.CREATE_INVOICE.REQUESTER), JsonObject.getString("Requester"));
    }

    public void expandInvoiceLines() {
        globalVariables.logger.info("Expand Invoice Lines");
        WebElement expandLines = globalVariables.commonFunc.findElement(Locators.CREATE_INVOICE.EXPAND_LINES);
        if (expandLines != null) {
            action.click(expandLines);
            action.waitInMiliSeconds(2000);
        }
    }

    public void clickSave() {
        globalVariables.logger.info("Click Save");
        WebElement saveButton = globalVariables.commonFunc.findElement(Locators.CREATE_INVOICE.SAVE_BUTTON);
        if (saveButton != null) {
            action.click(saveButton);
            action.waitInMiliSeconds(10000);
        }
    }

    /**
     * Sets a single cell in the Invoice Lines table by row index (0-based) and column name.
     * Use Invoices.INVOICE_LINE_COL_* constants for column names.
     */
    public void setInvoiceLineCell(int rowIndex, String columnName, String value) {
        String relXpath = INVOICE_LINE_COLUMN_XPATH.get(columnName);
        String controlType = INVOICE_LINE_COLUMN_CONTROL_TYPE.get(columnName);
        if (relXpath == null || controlType == null) {
            globalVariables.logger.warn("Unknown Invoice Line column: " + columnName);
            return;
        }
        WebElement row = globalVariables.commonFunc.findElement(Locators.INVOICE_LINES_TABLE.rowByIndex(rowIndex));
        if (row == null) {
            globalVariables.logger.warn("Invoice Line row not found: " + rowIndex);
            return;
        }
        WebElement cell = globalVariables.commonFunc.findElementWithParent(row, By.xpath(relXpath));
        if (cell == null) {
            globalVariables.logger.warn("Invoice Line cell not found: row=" + rowIndex + ", column=" + columnName);
            return;
        }
        switch (controlType) {
            case CONTROL_INPUT:
                action.setTextBoxValue(cell, value);
                break;
            case CONTROL_SELECT:
                action.setDropDownValue(cell, value);
                break;
            case CONTROL_CHECKBOX:
                action.setCheckBox(cell, "true".equalsIgnoreCase(value) || "1".equals(value));
                break;
            default:
                action.setTextBoxValue(cell, value);
        }
    }

    /**
     * Fills one row of the Invoice Lines table from a JSON object.
     * Keys must match column names (use Invoices.INVOICE_LINE_COL_* or header labels).
     * Skips keys with null or "null" value.
     */
    public void setInvoiceLineRow(int rowIndex, JSONObject rowData) {
        for (String key : rowData.keySet()) {
            String value = rowData.optString(key, "null");
            if (value == null || "null".equals(value) || value.isEmpty())
                continue;
            setInvoiceLineCell(rowIndex, key, value);
        }
    }
}
