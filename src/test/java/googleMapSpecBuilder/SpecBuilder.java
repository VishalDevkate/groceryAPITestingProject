package googleMapSpecBuilder;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class SpecBuilder {

	public static RequestSpecification reqspec;
	public static ResponseSpecification resspec;
	public static void specBuilder() {
		 reqspec = new RequestSpecBuilder()
		                .setRelaxedHTTPSValidation()
		                .setBaseUri("https://rahulshettyacademy.com")
		                .addQueryParam("key", "qaclick123")
		                .setContentType(ContentType.JSON)
		                .build();
		 resspec = new ResponseSpecBuilder()
		                .expectStatusCode(200)
		                .expectContentType(ContentType.JSON)
		                .expectHeader("server", "Apache/2.4.52 (Ubuntu)")
		                .build();
		                
	}
}
