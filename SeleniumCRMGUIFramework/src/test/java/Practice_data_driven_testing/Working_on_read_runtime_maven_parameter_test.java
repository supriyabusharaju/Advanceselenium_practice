package Practice_data_driven_testing;

import org.testng.annotations.Test;

public class Working_on_read_runtime_maven_parameter_test {
@Test
public void runtimeparamterTest() {
	String url =System.getProperty("url");
	System.out.println(url);
	String browser =System.getProperty("browser");
	System.out.println(browser);
	String username =System.getProperty("username");
	System.out.println(username);
	String password =System.getProperty("password");
	System.out.println(password);
}
}
