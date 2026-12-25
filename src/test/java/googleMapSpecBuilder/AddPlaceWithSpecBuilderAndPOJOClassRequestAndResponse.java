package googleMapSpecBuilder;

import java.util.ArrayList;
import java.util.List;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import pojoClasses.Location;
import pojoClasses.pojoClassAddPlaceRequest;
import pojoClasses.pojoClassAddPlaceResponse;

public class AddPlaceWithSpecBuilderAndPOJOClassRequestAndResponse extends SpecBuilder_withLogging {
	@Test
	public void addplace() throws Throwable {
		
		Location l = new Location();
		l.setLat(-24.555);
		l.setLng(34.8356);
		pojoClassAddPlaceRequest preq = new pojoClassAddPlaceRequest();
		preq.setLocation(l);
		preq.setAccuracy(100);
		preq.setName("ABC Limited");
		preq.setAddress("200, hinjewadi, pune");
		preq.setPhone_number("+080- 888888888");
		List<String> li = new ArrayList<String>();
		li.add("itservices");
		li.add("consultancy");
		preq.setTypes(li);
		preq.setWebsite("www.ABC.com");
		preq.setLanguage("English");
		
		specBuilder();
		SoftAssert st = new SoftAssert();
		
		RequestSpecification givenbody = RestAssured.given().log().all()
				.filter(new AllureRestAssured())
		                     .spec(reqspec)
		                     .body(preq);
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
