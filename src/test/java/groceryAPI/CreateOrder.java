package groceryAPI;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Properties;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;

public class CreateOrder {
	
	@Test
	public void createorder() throws Throwable, Throwable {
				
		Properties prop=new Properties();
		prop.load(new FileInputStream("src\\test\\java\\util\\Global.properties"));
		
		RestAssured.baseURI=prop.getProperty("base_url");
		String jbody = RestAssured.given().relaxedHTTPSValidation().log().all()
		                     .header("Authorization", prop.getProperty("Token"))
		                     .body("{\r\n"
		                     		+ "    \"cartId\": \""+prop.getProperty("cartID")+"\",\r\n"
		                     		+ "    \"customerName\": \"ABC\"\r\n"
		                     		+ "}")
		                     .contentType(ContentType.JSON)
		                     .when().post("/orders")
		                     .then().log().all().statusCode(201)
		                     .extract().body().asPrettyString();
		
		JsonPath js =new JsonPath(jbody);
		        String orderID = js.getString("orderId") ;
		        prop.setProperty("orderID", orderID);
		        FileOutputStream fop=new FileOutputStream("src\\test\\java\\util\\Global.properties");
				prop.store(fop, orderID);                   
					
	}
 

}
