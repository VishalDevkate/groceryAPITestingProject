package googleMapsDummy;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

public class GetPlace {
	
	@Test
	public void getPlace() throws Throwable, Throwable {
		
		Properties prop = new Properties();
		prop.load(new FileInputStream("src\\test\\java\\util\\Global.properties"));
		RestAssured.baseURI="https://rahulshettyacademy.com";
		String responsebody = RestAssured.given().log().all()
					.queryParams("place_id", prop.getProperty("place_id"), "key", "qaclick123")
					.when().get("/maps/api/place/get/json")
					.then().log().all().statusCode(200)
					.extract().body().asPrettyString();
		
		JsonPath js = new JsonPath(responsebody);
		SoftAssert st = new SoftAssert();
		st.assertEquals(js.getString("name"), "BajajFinSer");
		
		st.assertAll();
					
	}

}
