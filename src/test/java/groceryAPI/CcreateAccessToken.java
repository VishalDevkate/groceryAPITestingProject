package groceryAPI;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Properties;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;

public class CcreateAccessToken {
	
	@Test
	public void createAccessToken() throws Throwable, Throwable {
				
		Properties prop=new Properties();
		prop.load(new FileInputStream("src\\test\\java\\util\\Global.properties"));
		
		RestAssured.baseURI=prop.getProperty("base_url");
		double r = Math.random();
		String jbody = RestAssured.given().relaxedHTTPSValidation().log().all()
		                     .body("{\r\n"
		                     		+ "   \"clientName\": \"Srinivas Narayan\",\r\n"
		                     		+ "   \"clientEmail\": \"vv"+r+"ABC@example.com\"\r\n"
		                     		+ "}")
		                     .contentType(ContentType.JSON)
		                     .when().post("/api-clients")
		                     .then().log().all().statusCode(201)
		                     .extract().body().asPrettyString();
		
		System.out.println(jbody);
		JsonPath js=new JsonPath(jbody);
		String Token =js.getString("accessToken");
		prop.setProperty("Token", Token);
		FileOutputStream fop=new FileOutputStream("src\\test\\java\\util\\Global.properties");
		prop.store(fop, Token);					
	}

}
