package Oops;

public class Customer {
	int id;
	String name;
	int age;
	
	public Customer(int id, String name, int age) {
		super();
		this.id = id;
		this.name = name;                        // Source--> general constructor using fields..
		this.age = age;
		System.out.println("Argument constructor..");
	}
	public Customer() {
		
	}
	public static void main(String[] args) {
		Customer c= new Customer(16, "Dp", 40);
		System.out.println(c.age+"  "+c.name+"   "+c.age);
		
		Customer c1= new Customer();
		
	}

}

