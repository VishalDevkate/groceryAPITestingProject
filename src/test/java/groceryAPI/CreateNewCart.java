package groceryAPI;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Properties;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

public class CreateNewCart {

	@Test(groups = "cart")
	public void createNewCart() throws Throwable, Throwable {
		Properties prop=new Properties();
		prop.load(new FileInputStream("src\\test\\java\\util\\Global.properties"));
		
		RestAssured.baseURI=prop.getProperty("base_url");
		
		String jsonresponse = RestAssured.given().relaxedHTTPSValidation().log().all()
		                     .when().post("/carts")
		                     .then().log().all().statusCode(201)
		                     .extract().response().asPrettyString();
		
		System.out.println("----------------------------------------------------------------------");
		System.out.println(jsonresponse);
		JsonPath js=new JsonPath(jsonresponse);
		String cartId = js.getString("cartId");
		System.out.println("cart id ="+cartId);
		prop.setProperty("cartID", cartId);
		FileOutputStream fop=new FileOutputStream("src\\test\\java\\util\\Global.properties");
		prop.store(fop, cartId);
	}
}
