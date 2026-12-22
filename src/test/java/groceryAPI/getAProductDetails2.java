package groceryAPI;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

public class getAProductDetails2 {
	
	@Test
	public void getAProductsDetails() {
		RestAssured.baseURI="https://simple-grocery-store-api.click";
		RestAssured.given().log().all()
					.when().get("/products/1225")
					.then().log().all().statusCode(200);
	}
	
	@Test
	public void getAProductsDetails1() {
		SoftAssert st = new SoftAssert();
		RestAssured.baseURI="https://simple-grocery-store-api.click";
		String jsonresponse = RestAssured.given().log().all()
					.when().get("/products/1225")
					.then().log().all().statusCode(200)
					//.extract().response().asString();
					.extract().response().asPrettyString();
		System.out.println("***************************************");
		System.out.println(jsonresponse);
		
		//json parsing
		JsonPath js = new JsonPath(jsonresponse);
		System.out.println("id="+js.getInt("id"));
		System.out.println("category="+js.getString("category"));
		st.assertEquals(js.getInt("id"), 1225);
	}

}
