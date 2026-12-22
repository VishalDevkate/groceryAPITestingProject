package groceryAPI;

import java.io.FileInputStream;
import java.util.Properties;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class GetAllProducts2 {
	
	@Test
	public void getAllProducts() throws Throwable, Throwable {
		Properties prop=new Properties();
		prop.load(new FileInputStream("src\\test\\java\\util\\Global.properties"));
		
		RestAssured.baseURI=prop.getProperty("base_url");
		RestAssured.given().log().all()
					.when().get("/products")
					.then().log().all().statusCode(200);
	}
	
	@Test
	public void getAllProducts_fresh_produce() throws Throwable, Throwable{
		System.out.println("*********************************************");
		System.out.println("getAllProducts_fresh_produce");
			System.out.println("Category: Fresh Produce");
			Properties prop=new Properties();
			prop.load(new FileInputStream("src\\test\\java\\util\\Global.properties"));
			
			RestAssured.baseURI=prop.getProperty("base_url");
			RestAssured.given().log().all().param("category", "fresh-produce")
						.when().get("/products")
						.then().log().all().statusCode(200);
	}

	@Test
	public void getAllProducts_fresh_produce_Threeitems_available() throws Throwable, Throwable{
			System.out.println("*********************************************");
			System.out.println("getAllProducts_fresh_produce_Threeitems_available");
			System.out.println("Category: 3 items");
			Properties prop=new Properties();
			prop.load(new FileInputStream("src\\test\\java\\util\\Global.properties"));
			
			RestAssured.baseURI=prop.getProperty("base_url");
			RestAssured.given().log().all()
						.param("category", "fresh-produce")
						.param("results", 3)
						.param("available", true)  //not instock, "available" from contract
						.when().get("/products")
						.then().log().all().statusCode(200);
	}
}
