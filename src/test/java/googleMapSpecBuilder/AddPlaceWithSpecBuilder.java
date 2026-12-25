package googleMapSpecBuilder;

import java.io.File;

import org.testng.annotations.Test;

import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class AddPlaceWithSpecBuilder extends SpecBuilder_withLogging {
	@Test
	public void addplace() throws Throwable {
		specBuilder();
		RequestSpecification givenbody = RestAssured.given().log().all()
				              .filter(new AllureRestAssured())    //Allure reports
		                     .spec(reqspec)
		                     .body(new File("src\\test\\java\\payLoads\\AddPlacePayload.json"));
		Response whenbody = givenbody.when().post("/maps/api/place/add/json");
		String jbody = whenbody.then().log().all().spec(resspec).extract().body().asPrettyString();
		System.out.println(jbody);
		
	}

}
