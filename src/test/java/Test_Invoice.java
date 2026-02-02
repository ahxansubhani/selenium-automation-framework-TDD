import Controller.BaseController;
import PageObjects.*;
import PageObjects.Template.HeaderJsonTemplate;
import PageObjects.Template.InvoiceJsonTemplate;
import Services.Faker;
import org.json.JSONObject;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Test_Invoice extends BaseController {

    @Test(priority = 1, description = "Create Invoice", dataProvider = "testData")
    public void createInvoice(JSONObject headerData, JSONObject taskTypeData, JSONObject createInvoiceData, JSONObject invoiceLineData) {
        Login login = new Login(globalVariables);
        Header header = new Header(globalVariables);
        Invoices invoices = new Invoices(globalVariables);
        assert login.IsAt();
        login.login();
        assert header.IsAt();
        header.navigateToPage(headerData);
        assert invoices.IsAtInvoicesPage();
        invoices.TaskTypeSelect(taskTypeData);
        assert invoices.IsAtCreateInvoicePage();
        invoices.createInvoice(createInvoiceData);
        invoices.expandInvoiceLines();
        invoices.setInvoiceLineRow(0, invoiceLineData);
        invoices.clickSave();
    }

    @DataProvider(name = "testData")
    public Object[][] invoiceTestData() {
        HeaderJsonTemplate template = new HeaderJsonTemplate();
        template.NavigateToPage = "Invoices";
        InvoiceJsonTemplate.TaskType taskTypeTemplate = new InvoiceJsonTemplate.TaskType();
        taskTypeTemplate.TaskType = "Create Invoice";
        InvoiceJsonTemplate.CreateInvoice createInvoiceTemplate = new InvoiceJsonTemplate.CreateInvoice();
        createInvoiceTemplate.BusinessUnit = "US1 Business Unit";
        createInvoiceTemplate.Supplier = "Dell Inc.";
        createInvoiceTemplate.SupplierSite = "Dell US1";
        createInvoiceTemplate.Number = Faker.number(10);
        createInvoiceTemplate.Amount = "1000";
        createInvoiceTemplate.Type = "Standard";
        createInvoiceTemplate.Description = "Test Invoice";
        createInvoiceTemplate.Date = Faker.dateMdyy(-1);
        createInvoiceTemplate.PaymentTerms = "Immediate";
        createInvoiceTemplate.TermsDate = Faker.dateMdyy(2);
        InvoiceJsonTemplate.InvoiceLine invoiceLineTemplate = new InvoiceJsonTemplate.InvoiceLine();
        invoiceLineTemplate.Type = "Item";
        invoiceLineTemplate.Amount = "1";
        invoiceLineTemplate.DistributionCombinationID = "101.10.52496.110.000.000";
        return new Object[][]{{template.HeaderJson(), taskTypeTemplate.TaskTypeJson(), createInvoiceTemplate.CreateInvoiceJson(), invoiceLineTemplate.InvoiceLineJson()}};
    }
    
}
