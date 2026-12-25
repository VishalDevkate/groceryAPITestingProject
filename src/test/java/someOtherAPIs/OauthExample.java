package someOtherAPIs;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

public class OauthExample {
	private static final String CLIENT_ID="Replace CLIENT_ID here";
	private static final String CLIENT_SECRET ="Replace CLIENT_SECRET here";
	private static final String PAYPAL_OAUTH_URL ="https://api.sandbox.paypal.com/v1/oauth2/token";
	private static final String PAYPAL_API_URL ="https://api.sandbox.paypal.com/v2/invoicing/templates";
	private static  String accesstoken;
	@Test
	public void oAuth() {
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

