package testNG_practice;

import org.testng.annotations.Test;

public class testNG_parameters {
@Test
public void test() {
	System.out.println("test");
}
@Test
public void test1() {
	System.out.println("test-1");
}
@Test 
public void test2() {
	System.out.println("test -2");
}
@Test(priority = 0)
public void priority() {
	System.out.println("priority");
}
@Test(priority =-1)
public void priority_1() {
	System.out.println("priority-1");
}
@Test(priority=1)
public void priority_2() {
	System.out.println("priority-2");
}
//if we give multiple parameters in dependsonmethod parameter they are executed based on priority 
//if priorities are not assigned to the methods then they are executed based on the order we pass in the arguments 
@Test (dependsOnMethods = {"priority_2","priority_1"})
public void demo() {
	System.out.println("demo-1");
}
}
