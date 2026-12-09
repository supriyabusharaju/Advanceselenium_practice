package Practice_data_driven_testing;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class Working_on_read_data_from_json {
public static void main(String[] args) throws Throwable, IOException, ParseException {
	
	// PARSE JSON PHYSICAL FILE IN TO JAVA OBJECT USING JSONPARSE CLASS
	JSONParser par =new JSONParser();
	Object obj =par.parse(new FileReader("C:\\Users\\Lenovo\\Desktop\\data\\app_common_data.json"));
	
	//CONVERSION TO JSON OBJECT USING DOWNCASTING
	JSONObject map =  (JSONObject)obj;
	
	//GET THE VALUE FROM THE JSON FILE USING KEY
	System.out.println(map.get("url"));
	System.out.println(map.get("browser"));
	System.out.println(map.get("username"));
	System.out.println(map.get("password"));
	
}
}
