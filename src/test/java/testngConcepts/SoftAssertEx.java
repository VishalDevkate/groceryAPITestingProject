package testngConcepts;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssertEx {
	
	@Test
	public void stAssert() {
		SoftAssert st =new SoftAssert();
		int ExpStatusCode = 200;
		int ActStatusCode = 201 ; // API Response
		
		System.out.println("A");
		st.assertEquals(ActStatusCode, ExpStatusCode);
		System.out.println("B");
		
		st.assertAll();
		
}

}
