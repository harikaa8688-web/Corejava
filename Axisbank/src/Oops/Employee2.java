package Oops;

public class Employee2 {
	
	public  Employee2() {
		System.out.println("Constructor");
	}
	public Employee2(int id) {
		System.out.println("int argument constructor id::"+id);
	}

	public Employee2(int id, String name) {
		System.out.println("Multiple agrs constructor id::"+id+"   name::"+name);
	}
	public static void main(String[] args) {
		Employee2 e=new Employee2();
		Employee2 e1=new Employee2(46);
		Employee2 e2=new Employee2(44,"Harika");
		
	}
}
