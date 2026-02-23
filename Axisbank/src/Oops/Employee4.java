package Oops;

public class Employee4 {
	int id;
	String name;
	long salary;
	
	public Employee4() {
		System.out.println("Zero arg constructor..");
	}
	
	public Employee4(int id, String name, long salary) {
			this.id=id;
			this.name=name;
			this.salary=salary;
			System.out.println("argument constructor..");
	}

	public static void main(String[] args) {
		
		Employee4 e= new Employee4();
		System.out.println(e.id+"  "+e.name+"   "+e.salary);
		
		Employee4 e1= new Employee4(45, "Sowmya", 180000l);
		System.out.println(e1.id+"   "+e1.name+"  "+e1.salary);
		
	}
}
