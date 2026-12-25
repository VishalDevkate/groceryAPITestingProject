package someOtherAPIs;

import java.io.File;

import org.testng.annotations.Test;

import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.RestAssured;
import io.restassured.response.Response;

public class UploadFile {
	@Test
	public void uploadFile() {
		File f = new File("src\\test\\java\\someOtherAPIs\\FileToBeUploaded.txt");
		Response response = RestAssured.given().relaxedHTTPSValidation().log().all()
							.filter(new AllureRestAssured())	
		                     .multiPart("file",f,"text/html;charset=utf-8")
		                     .when().post("https://the-internet.herokuapp.com/upload")
		                     .thenReturn();
		System.out.println(response.prettyPrint());
		response.then().statusCode(200);
		                     
	}

}
