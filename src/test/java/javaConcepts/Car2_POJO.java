package javaConcepts;

public class Car2_POJO {
	
	String Model;
	public String getModel() {
		return Model;
	}

	public void setModel(String model) {
		Model = model;
	}

	public int getPrice() {
		return Price;
	}

	public void setPrice(int price) {
		Price = price;
	}

	int Price;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Car2_POJO c = new Car2_POJO();
		c.setModel("BMW");
		c.setPrice(20000);
		System.out.println(c.getModel());
		System.out.println(c.getPrice());
	}

}
