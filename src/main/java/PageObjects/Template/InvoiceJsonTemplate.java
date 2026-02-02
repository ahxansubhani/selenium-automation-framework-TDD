package PageObjects.Template;

import org.json.JSONObject;

public class InvoiceJsonTemplate {

    public static class TaskType {
        public String TaskType = "null";

        public JSONObject TaskTypeJson() {
            JSONObject obj = new JSONObject();
            obj.put("TaskType", TaskType);
            return obj;
        }
    }

    public static class CreateInvoice {
        public String IdentifyingPO = "null";
        public String BusinessUnit = "null";
        public String Supplier = "null";
        public String SupplierSite = "null";
        public String LegacyEntity = "null";
        public String InvoiceGroup = "null";
        public String Number = "null";
        public String Amount = "null";
        public String Currency = "null";
        public String Type = "null";
        public String Description = "null";
        public String Date = "null";
        public String PaymentTerms = "null";
        public String TermsDate = "null";
        public String Requester = "null";

        public JSONObject CreateInvoiceJson() {
            JSONObject obj = new JSONObject();
            obj.put("IdentifyingPO", IdentifyingPO);
            obj.put("BusinessUnit", BusinessUnit);
            obj.put("Supplier", Supplier);
            obj.put("SupplierSite", SupplierSite);
            obj.put("LegacyEntity", LegacyEntity);
            obj.put("InvoiceGroup", InvoiceGroup);
            obj.put("Number", Number);
            obj.put("Amount", Amount);
            obj.put("Currency", Currency);
            obj.put("Type", Type);
            obj.put("Description", Description);
            obj.put("Date", Date);
            obj.put("PaymentTerms", PaymentTerms);
            obj.put("TermsDate", TermsDate);
            obj.put("Requester", Requester);
            return obj;
        }
    }

    public static class InvoiceLine {
        public String Type = "null";
        public String Amount = "null";
        public String DistributionCombinationID = "null";

        public JSONObject InvoiceLineJson() {
            JSONObject obj = new JSONObject();
            obj.put("Type", Type);
            obj.put("Amount", Amount);
            obj.put("Distribution Combination ID", DistributionCombinationID);
            return obj;
        }
    }
}
