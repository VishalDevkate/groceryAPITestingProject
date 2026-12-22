package javaConcepts;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

public class WorkWithProp {
	
	public static void main(String[] args) throws Throwable, Throwable {
		Properties prop = new Properties();
		prop.load(new FileInputStream("src\\test\\java\\javaConcepts\\Global.properties"));
		System.out.println(prop.getProperty("baseurl"));
		System.out.println(prop.getProperty("productid"));
		prop.setProperty("AccessToken", "12345");
		
		FileOutputStream fop = new FileOutputStream("src\\test\\java\\javaConcepts\\Global.properties");
		prop.store(fop, "accessToken");
	}

}
