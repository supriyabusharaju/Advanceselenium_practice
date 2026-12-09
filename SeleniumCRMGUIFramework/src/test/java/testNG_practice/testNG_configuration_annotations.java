package testNG_practice;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;
public class testNG_configuration_annotations {
	@BeforeSuite
	public void BS() {
		System.out.println("before suite ");
	}
	@BeforeClass
	public void BC() {
		System.out.println("before class ");
	}
@BeforeMethod
public void BM() {
	System.out.println("before method ");
}
@Test
public void test() {
	System.out.println("during test ");
}
@Test
public void test_1() {
	System.out.println("during test 1");
}
@AfterMethod
public void AM() {
	System.out.println("after method");
}
@AfterClass
public void AC() {
	System.out.println("after class ");
}
@AfterSuite
public void AS() {
	System.out.println("after suite ");
}
}
