package basicOperationsWithoutGlobalVariables;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class GetAllProducts1 {
	
	@Test
	public void getAllProducts() {
		RestAssured.baseURI="https://simple-grocery-store-api.click";
		RestAssured.given().log().all()
					.when().get("/products")
					.then().log().all().statusCode(200);
	}
	
	@Test
	public void getAllProducts_fresh_produce(){
		System.out.println("*********************************************");
		System.out.println("getAllProducts_fresh_produce");
			System.out.println("Category: Fresh Produce");
			RestAssured.baseURI="https://simple-grocery-store-api.click";
			RestAssured.given().log().all().param("category", "fresh-produce")
						.when().get("/products")
						.then().log().all().statusCode(200);
	}

	@Test
	public void getAllProducts_fresh_produce_Threeitems_available(){
			System.out.println("*********************************************");
			System.out.println("getAllProducts_fresh_produce_Threeitems_available");
			System.out.println("Category: 3 items");
			RestAssured.baseURI="https://simple-grocery-store-api.click";
			RestAssured.given().log().all()
						.param("category", "fresh-produce")
						.param("results", 3)
						.param("available", true)  //not instock, "available" from contract
						.when().get("/products")
						.then().log().all().statusCode(200);
	}
}
