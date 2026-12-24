package googleMapSpecBuilder;

import java.io.FileOutputStream;
import java.io.PrintStream;
import java.util.Date;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class SpecBuilder_withLogging {
	public static RequestSpecification reqspec;
	public static ResponseSpecification resspec;
	public static void specBuilder() throws Throwable {
		String fileName="LogFile_"+new Date().getTime() + ".txt";
		PrintStream log =new PrintStream(new FileOutputStream("src\\test\\java\\logFiles\\"+fileName));
		 reqspec = new RequestSpecBuilder()
		                .setRelaxedHTTPSValidation()
		                .setBaseUri("https://rahulshettyacademy.com")
		                .addQueryParam("key", "qaclick123")
		                .setContentType(ContentType.JSON)
		                .addFilter(RequestLoggingFilter.logRequestTo(log))
		                .addFilter(ResponseLoggingFilter.logResponseTo(log))
		                .build();
		 resspec = new ResponseSpecBuilder()
		                .expectStatusCode(200)
		                .expectContentType(ContentType.JSON)
		                .expectHeader("server", "Apache/2.4.52 (Ubuntu)")
		                .build();
		                
	}
}
