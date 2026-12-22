package groceryAPI;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class DeleteAnItem {
	
		@Test
		public void deleteAnitem() throws Throwable, IOException {
		Properties prop=new Properties();
		prop.load(new FileInputStream("src\\test\\java\\util\\Global.properties"));
		
		RestAssured.baseURI=prop.getProperty("base_url");
		RestAssured.given().relaxedHTTPSValidation().log().all()
							.contentType(ContentType.JSON)
							.when().delete("/carts/"+prop.getProperty("cartID")+"/items/"+prop.getProperty("productID"))
							.then().log().all().statusCode(204);
		}

}
