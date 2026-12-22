package googleMapsDummy;

import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

public class AddPlace {
	
	@Test
	public void addplace() {
		RestAssured.baseURI="https://rahulshettyacademy.com";
		String jbody = RestAssured.given().relaxedHTTPSValidation().log().headers().queryParam("key", "qaclick123")
		                    .body("{\r\n"
		                    		+ "  \"location\": {\r\n"
		                    		+ "    \"lat\": -38.383494,\r\n"
		                    		+ "    \"lng\": 33.427362\r\n"
		                    		+ "  },\r\n"
		                    		+ "  \"accuracy\": 50,\r\n"
		                    		+ "  \"name\": \"BajajFinSer\",\r\n"
		                    		+ "  \"phone_number\": \"(+91) 983 893 3937\", \r\n"
		                    		+ "  \"address\": \"29, side layout, cohen 09\",\r\n"
		                    		+ "  \"types\": [\r\n"
		                    		+ "    \"shoe park\",\r\n"
		                    		+ "    \"shop\"\r\n"
		                    		+ "  ],\r\n"
		                    		+ "  \"website\": \"http://google.com\",\r\n"
		                    		+ "  \"language\": \"French-IN\"\r\n"
		                    		+ "}\r\n"
		                    		+ "")
		                    .when().post("/maps/api/place/add/json")
		                    .then().log().headers().statusCode(200)
		                    .header("server", Matchers.equalTo("Apache/2.4.52 (Ubuntu)"))		                    
		                    .extract().body().asPrettyString();
		   
		JsonPath js=new JsonPath(jbody);
		String placeID = js.getString("place_id");
		System.out.println("place id ="+placeID);
	}

}
