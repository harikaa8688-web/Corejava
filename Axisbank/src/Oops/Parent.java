package Oops;

public class Parent {
	
	public void m1() {
		System.out.println("Method M1");
	}
	public void m1(int id) {
		System.out.println("Method m1::"+id);
	}

	public static void main(String[] args) {
		Parent p= new Parent();
		p.m1();
		p.m1(23);
	}
}
