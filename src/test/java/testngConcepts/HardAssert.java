package testngConcepts;

import org.testng.Assert;
import org.testng.annotations.Test;

public class HardAssert {
	
	@Test
	public void hardAssert() {
		
		int expStatusCode = 200;
		int actualStatusCode = 201;
		
		System.out.println("A");
		Assert.assertEquals(actualStatusCode, expStatusCode);
		System.out.println("B");
	}

}
