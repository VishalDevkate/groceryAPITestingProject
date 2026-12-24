package testngConcepts;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class ParamWithArray {
	
	@Test(dataProvider = "getdata1")
	public void addPlace1(String cname, String phone, String address) {
		//given(), when(), then() for Addplace http req
		System.out.println("Company name is "+cname+" phone is"+phone+" address is "+address);
		
	}
	
	@Test(dataProvider = "getdata2")
	public void addPlace2(String cname, String phone, String address) {
		//given(), when(), then() for Addplace http req
		System.out.println("Company name is "+cname+" phone is"+phone+" address is "+address);
		
	}
	
	@DataProvider
	public Object[][] getdata1() {
		Object obj[][]=new Object[3][3];
		
		obj[0][0]="cName1";
		obj[0][1]="9972278770";
		obj[0][2]="Bangalore";
		
		obj[1][0]="cName2";
		obj[1][1]="9972278771";
		obj[1][2]="Mysore";
		
		obj[2][0]="cName3";
		obj[2][1]="9972278772";
		obj[2][2]="Mangalore";
		
		return obj;
	}
 
	@DataProvider
	public Object[][] getdata2() {
		Object obj[][]=new Object[3][3];
		
		obj[0][0]="cName1";
		obj[0][1]="9972278770";
		obj[0][2]="Bangalore";
		
		obj[1][0]="cName2";
		obj[1][1]="9972278771";
		obj[1][2]="Mysore";
		
		obj[2][0]="cName3";
		obj[2][1]="9972278772";
		obj[2][2]="Mangalore";
		
		return obj;
	}
}
