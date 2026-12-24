package javaConcepts;

public class Car1 {
	String model;
	int price;
	public Car1(String model,int price) {
		this.model=model;
		this.price=price;
	}
	public static void main(String[] args) {
		Car1 c = new Car1("BMW",20000);
		System.out.println(c.model);
		System.out.println(c.price);
	}
 
}