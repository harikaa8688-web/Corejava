package Oops;

public class Child extends Parent{

	// Over riding

	
	@Override
	public void m1() {
		System.out.println("Method M1");
	}
	public void m1(int id) {
		System.out.println("Method m1::"+id);
	}

	public static void main(String[] args) {
		Parent p= new Parent();
		p.m1();
		p.m1(89);
	}
}

// Both method name and parameter are same but in different classes 

// over ride requires a inheritance; 
