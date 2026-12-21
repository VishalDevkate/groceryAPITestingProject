//https://github.com/vdespa/Postman-Complete-Guide-API-Testing/blob/main/simple-grocery-store-api.md
package groceryAPI;

import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

public class GetStatus {
	
	@Test
	public void getStatus() {
		// built class <---RestAssured
		//given() <---RestAssured , Queryparameter, contentType, Headers
		//when()<----http request, Resource
		//then() <---- expect values
		
		RestAssured.baseURI="https://simple-grocery-store-api.click";
		RestAssured.given().log().all()
		                     .when().get("/status")
		                     .then().log().all().statusCode(201)
		                     .body("status", Matchers.equalTo("UP"));
		
	}
	
	@Test
	public void getStatus_checkBody() {
		RestAssured.baseURI="https://simple-grocery-store-api.click";
		String jsonResponse = RestAssured.given().log().all()
					.when().get("/status")
					.then().statusCode(200)
					.extract().response().asPrettyString();
		System.out.println("******************************");
		System.out.println(jsonResponse);
		
		JsonPath js = new JsonPath(jsonResponse);
		System.out.println("JsonPath"+js);
		
	}
	
	
}
