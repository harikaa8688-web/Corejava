package Oops;

public class Overloading1 {
	
	// same class-- if method name is same, then no.of parameters should be different
	public void m1() {
		System.out.println("m1 method");
	}
	
	public void m1(int id) {
		System.out.println("this is m1 method::"+id);
			
	}
	public void m1(int i, String name) {
		System.out.println("m1 method::"+i+"Name::"+name);	
	}
	
	public void m1(int i, String name, float miles) {
		
		System.out.println("m1 method::"+i+"Name.."+name+"Miles..."+miles);
	}
	public static void main(String[] args) {
		Overloading1 o1=new Overloading1();
		o1.m1();
		o1.m1(25);
		o1.m1(15,"Harika");
		o1.m1(90, "Harika",12.9f);
	}

}
