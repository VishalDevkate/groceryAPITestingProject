package testngConcepts;

import org.testng.annotations.Test;

public class DependancyExample {
	@Test(priority=1)
	public void getStatus() {
		//api request code to getstatus
		System.out.println("getstatus");
	}
	@Test(priority=2, dependsOnMethods = "getStatus")
	public void getAllproducts() {
		//api request code to getAllproducts
		System.out.println("getAllProducts");
	}
	@Test(priority=3)
	public void createCart() {
		//api request code to createCart
		System.out.println("createCart");
	}
}
