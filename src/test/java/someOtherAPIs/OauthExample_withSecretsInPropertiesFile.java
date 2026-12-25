package someOtherAPIs;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

public class OauthExample_withSecretsInPropertiesFile {
	private static String CLIENT_ID;
	private static String CLIENT_SECRET;
	private static final String PAYPAL_OAUTH_URL ="https://api.sandbox.paypal.com/v1/oauth2/token";
	private static final String PAYPAL_API_URL ="https://api.sandbox.paypal.com/v2/invoicing/templates";
	private static  String accesstoken;
	@Test
	public void oAuth() throws Throwable, Throwable {
		Properties prop = new Properties();
		prop.load(new FileInputStream("src\\test\\java\\someOtherAPIs\\oAuth.properties"));
		CLIENT_ID = prop.getProperty("CLIENT_ID");
		CLIENT_SECRET = prop.getProperty("CLIENT_SECRET");
				
		RestAssured.baseURI=PAYPAL_OAUTH_URL;
		String body = RestAssured.given().auth().preemptive().basic(CLIENT_ID,CLIENT_SECRET)
		                                .param("grant_type", "client_credentials")
		                                .when().post()
		                                .then().extract().body().asPrettyString();
		
		System.out.println(body);
		JsonPath js =new JsonPath(body);
		accesstoken=js.getString("access_token");
		System.out.println(accesstoken);
		
		System.out.println("---------------------------------------------------------------------------------------------");
		RestAssured.baseURI=PAYPAL_API_URL;
		String body1 = RestAssured.given().log().all().header("Authorization","Bearer "+accesstoken)
		                     .when().get()
		                     .then().log().all().extract().body().asPrettyString();
		
		System.out.println(body1);
		
	}
}

