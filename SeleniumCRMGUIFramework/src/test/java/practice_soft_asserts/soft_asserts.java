package practice_soft_asserts;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class soft_asserts {
@Test
public void test() {
	SoftAssert sa= new SoftAssert();
	String a ="HELLO";
	String a1="Hello";
	sa.assertEquals(a, a1);
	Boolean b = true;
	Boolean b1 = false;
	sa.assertEquals(b,b1);
	String c ="HI";
	String c1="HI";
	sa.assertEquals(c, c1);
	sa.assertAll();
}
}
