package Datadriventetesting;

import java.io.FileReader;
import java.io.IOException;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class Readingdatafromjsonfile {

	public static void main(String[] args) throws IOException, ParseException {
		// TODO Auto-generated method stub
		JSONParser jsonparse = new JSONParser();
        FileReader reader = new FileReader("./src\\test\\resources\\commondata.json");
        
        Object javaobj = jsonparse.parse(reader);
        JSONObject obj = (JSONObject) javaobj;
        
        String BROWSER = obj.get("browser").toString();
        String URL = obj.get("url").toString();
        String USERNAME = obj.get("username").toString();
        String PASSWORD = obj.get("password").toString();
        
        System.out.println(BROWSER);
        System.out.println(URL);
        System.out.println(USERNAME);
        System.out.println(PASSWORD);// reading datat from multiple row excel //
	}

}
