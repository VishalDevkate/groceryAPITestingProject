package googleMapsDummy;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Properties;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;

public class AddPlace_withJSONFilePayload {
	
	@Test
	public void addPlace1() throws Throwable, Throwable {
		RestAssured.baseURI = "https://rahulshettyacademy.com";
		
		String jsonresponse = RestAssured.given().log().all().queryParam("key", "qaclick123")
					.contentType(ContentType.JSON)
					.body(new File("src\\test\\java\\payLoads\\AddPlacePayload.json"))
					.when().post("/maps/api/place/add/json")
					.then().log().all().statusCode(200)
					.extract().body().asPrettyString();
		
		JsonPath js = new JsonPath(jsonresponse);
		SoftAssert st = new SoftAssert();
		st.assertEquals(js.getString("status"), "OK");
		
		System.out.println("place with id "+js.getString("place_id")+" added");
		
		Properties prop = new Properties();
		
		prop.load(new FileInputStream("src\\test\\java\\util\\Global.properties"));
		prop.setProperty("place_id", js.getString("place_id"));
		prop.store(new FileOutputStream("src\\test\\java\\util\\Global.properties"), "place_id Saved");
		
		st.assertAll();
		
	}

}
