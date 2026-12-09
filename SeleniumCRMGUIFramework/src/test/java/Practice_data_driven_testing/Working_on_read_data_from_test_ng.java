package Practice_data_driven_testing;

import org.testng.annotations.Test;
import org.testng.xml.XmlTest;

public class Working_on_read_data_from_test_ng {
@Test
public void sampleTest(XmlTest test) {
	System.out.println("execute  sampletest");
	System.out.println(test.getParameter("browser"));
	System.out.println(test.getParameter("url"));
	System.out.println(test.getParameter("password"));
	
}
}
