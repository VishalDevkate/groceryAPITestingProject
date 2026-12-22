package basicOperationsWithoutGlobalVariables;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

public class getAProductDetails1 {
	
	@Test
	public void getAProductsDetails() throws Throwable, Throwable {
		Properties prop=new Properties();
		prop.load(new FileInputStream("src\\test\\java\\util\\Global.properties"));
		
		RestAssured.baseURI=prop.getProperty("base_url");
		RestAssured.given().log().all()
					.when().get("/products/1225")
					.then().log().all().statusCode(200);
	}
	
	@Test
	public void getAProductsDetails1() throws Throwable, IOException {
		SoftAssert st = new SoftAssert();
		Properties prop=new Properties();
		prop.load(new FileInputStream("src\\test\\java\\util\\Global.properties"));
		
		RestAssured.baseURI=prop.getProperty("base_url");
		String jsonresponse = RestAssured.given().log().all()
					.when().get("/products/1225")
					.then().log().all().statusCode(200)
					//.extract().response().asString();
					.extract().response().asPrettyString();
		System.out.println("***************************************");
		System.out.println(jsonresponse);
		
		//json parsing
		JsonPath js = new JsonPath(jsonresponse);
		System.out.println("id="+js.getInt("id"));
		System.out.println("category="+js.getString("category"));
		st.assertEquals(js.getInt("id"), 1225);
	}

}
