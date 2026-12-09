package Practice_data_driven_testing;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class Sample_data_driven_testing {
public static void main(String[] args) throws IOException {
	
	//STEP -1 GET THE JAVA REPRESENTATION OF OBJECT OF THE PHYSICAL FILE 
	FileInputStream fis = new FileInputStream("C:\\Users\\Lenovo\\Desktop\\data\\common_data.properties");

	//STEP -2 USING PROPERTIES CLASS LOAD ALL THE KEYS 
	Properties pobj= new Properties();
	pobj.load(fis);
	
	//STEP -3 GET THE VALUE BASED ON THE KEY 
	System.out.println(pobj.getProperty("url")); 
}
}
