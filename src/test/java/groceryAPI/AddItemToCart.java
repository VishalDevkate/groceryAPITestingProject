package groceryAPI;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Properties;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;

public class AddItemToCart {
	
	@Test//(dependsOnGroups = "cart")
	public void addItemToCart() throws Throwable, Throwable {
				
		Properties prop=new Properties();
		prop.load(new FileInputStream("src\\test\\java\\util\\Global.properties"));
		
		RestAssured.baseURI=prop.getProperty("base_url");
		String jsres = RestAssured.given().relaxedHTTPSValidation().log().all()
							.contentType(ContentType.JSON)
		                     .body("{\r\n"
		                     		+ "   \"productId\": 1225\r\n"
		                     		+ "}")
		                     .when().post("/carts/"+prop.getProperty("cartID")+"/items")
		                     .then().log().all().statusCode(201)
		                     .extract().response().asPrettyString();
		JsonPath js=new JsonPath(jsres);
		int productid = js.getInt("itemId");
		System.out.println("product id ="+productid);
		prop.setProperty("productID", productid+"");
		
		FileOutputStream fop=new FileOutputStream("src\\test\\java\\util\\Global.properties");
		prop.store(fop, productid+"");
		                     
}

}
