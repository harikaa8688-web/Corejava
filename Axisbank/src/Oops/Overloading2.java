package Oops;

public class Overloading2 {
	
	// if no.of parameters are same, data types should be different.
	public void m1(int id) {
		System.out.println("int parameter::"+id);
	}
	public void m1(String name) {
		System.out.println("String Parameter::"+name);
	}
	public void m1(long mobile) {
		System.out.println("Long Parameter::"+mobile);
	}
	public void m1(float miles) {
		System.out.println("Float Parameter::"+miles);
	}
	public void m1(char grade) {
		System.out.println("Char Parameter::"+grade);
	}

	public static void main(String[] args) {
		Overloading2 o2=new Overloading2();
		o2.m1(10);
		o2.m1("Harika");
		o2.m1(928832984984984984l);
		o2.m1(99.5f);
		o2.m1('A');
	}
}
