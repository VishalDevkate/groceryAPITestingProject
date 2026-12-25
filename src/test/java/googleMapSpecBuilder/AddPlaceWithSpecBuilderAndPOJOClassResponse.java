package googleMapSpecBuilder;

import java.io.File;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import pojoClasses.pojoClassAddPlaceResponse;

public class AddPlaceWithSpecBuilderAndPOJOClassResponse extends SpecBuilder_withLogging {
	@Test
	public void addplace() throws Throwable {
		specBuilder();
		SoftAssert st = new SoftAssert();
		RequestSpecification givenbody = RestAssured.given().log().all()
				.filter(new AllureRestAssured())
		                     .spec(reqspec)
		                     .body(new File("src\\test\\java\\payLoads\\AddPlacePayload.json"));
		Response whenbody = givenbody.when().post("/maps/api/place/add/json");
		 pojoClassAddPlaceResponse pojoresponse = whenbody.then().log().all().spec(resspec).extract().body().as(pojoClassAddPlaceResponse.class);
		
		 System.out.println("status --->"+pojoresponse.getStatus());
		 System.out.println("scope -->"+pojoresponse.getScope());
		 System.out.println("place_id -->"+pojoresponse.getPlace_id());
		 System.out.println("id--->"+pojoresponse.getId());
		 st.assertEquals(pojoresponse.getStatus(), "OK");
		 st.assertEquals(pojoresponse.getScope(), "APP");
		 
		 st.assertAll();
		
	}

}
