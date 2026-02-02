package PageObjects.Template;
import org.json.JSONObject;

public class HeaderJsonTemplate {

    public String NavigateToPage = "null";
    public JSONObject HeaderJson(){
        JSONObject obj = new JSONObject();
        obj.put("NavigateToPage", NavigateToPage);
        return obj;
    }
}
