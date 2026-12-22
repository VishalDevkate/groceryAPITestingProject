//https://github.com/vdespa/Postman-Complete-Guide-API-Testing/blob/main/simple-grocery-store-api.md
package basicOperationsWithoutGlobalVariables;

import org.hamcrest.Matchers;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

public class GetStatus1 {
/*	
	@Test
	public void getStatus() {
		// builtin class <---RestAssured
		//given() <---RestAssured , Queryparameter, contentType, Headers, body
		//when()<----http request type(get, post etc.), Resource, path parameter
		//then() <---- expect values
		
		RestAssured.baseURI="https://simple-grocery-store-api.click";
		RestAssured.given().log().all()
		                     .when().get("/status")
		                     .then().log().all().statusCode(201)
		                     .body("status", Matchers.equalTo("UP"));  //Matchers is class from hamcrest, you can do validations without JSON parsing.
		
	}
*/	
	@Test
	public void getStatus_verifyResponseBodyElement() {
		SoftAssert st = new SoftAssert();
		RestAssured.baseURI="https://simple-grocery-store-api.click";
		String jsonResponse = RestAssured.given().log().all()
					.when().get("/status")
					.then().statusCode(200)
					.extract().response().asPrettyString();
		System.out.println("******************************");
		System.out.println(jsonResponse);
		
		JsonPath js = new JsonPath(jsonResponse);
		System.out.println("JsonPath"+js);
		System.out.println(js.getString("status"));
		st.assertEquals(js.getString("status"), "Up");
		
		st.assertAll();
	}
	
	
}
