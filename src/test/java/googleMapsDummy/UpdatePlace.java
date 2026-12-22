package googleMapsDummy;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class UpdatePlace {
	
	@Test
	public void updatePlace() throws FileNotFoundException, IOException {
		Properties prop = new Properties();
		prop.load(new FileInputStream("src\\test\\java\\util\\Global.properties"));
		RestAssured.baseURI="https://rahulshettyacademy.com";
		RestAssured.given().log().all()
					.queryParam("key", "qaclick123")
					.contentType(ContentType.JSON)
					.body("{\r\n"
							+ "\"place_id\":\""+prop.getProperty("place_id")+"\",\r\n"
							+ "\"address\":\"70 Summer walk, USA\",\r\n"
							+ "\"key\":\"qaclick123\"\r\n"
							+ "}\r\n"
							+ "")
					.when().put("/maps/api/place/update/json")
					.then().log().all().statusCode(200)
					.body("msg", Matchers.equalTo("Address successfully updated"));
	}
}
