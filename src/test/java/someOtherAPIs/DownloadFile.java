package someOtherAPIs;

import java.io.File;
import java.nio.file.Files;

import org.testng.annotations.Test;

import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.RestAssured;
import io.restassured.response.Response;

public class DownloadFile {
	
	@Test
	public void downloadFile() throws Throwable {
		Response res = RestAssured.given().relaxedHTTPSValidation().log().all()
				.filter(new AllureRestAssured())
		                     .when().get("https://reqres.in/api/users")
		                     .thenReturn();
		System.out.println(res.prettyPrint());
		byte[] bytes = res.getBody().asByteArray();
		File f = new File("src\\test\\java\\someOtherAPIs\\downloadedFile.json");
		Files.write(f.toPath(), bytes);	
		
	}

}
