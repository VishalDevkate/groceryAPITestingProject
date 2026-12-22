package googleMapsDummy;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class DeletePlace {
	
	@Test
	public void deletePlace() throws FileNotFoundException, IOException {
		
		Properties prop = new Properties();
		prop.load(new FileInputStream("src\\test\\java\\util\\Global.properties"));
		RestAssured.baseURI="https://rahulshettyacademy.com";
		RestAssured.given().log().all()
					.queryParam("key", "qaclick123")
					.contentType(ContentType.JSON)
					.body("{\r\n"
							+ "  \"place_id\":\""+prop.getProperty("place_id")+"\"\r\n"
							+ "}\r\n"
							+ "")
					.when().delete("/maps/api/place/delete/json")
					.then().log().all()
					.body("status", Matchers.equalTo("OK"));
	}

}
