package Oops;

public class Employee3 {

	int id; // 0
    String name; // null
	long salary; // 0        default values
	
	public Employee3() {
		System.out.println("Constructor");
	}
	
	public Employee3(int empId) {
		id=empId;
		System.out.println("int arg constructor");
	}
	public Employee3(int empId,String empname) {
		id=empId;
		name=empname;
		
		System.out.println("Int and stringconstrustor..");
	}
	public Employee3(int empId,String empname,long Empsalary) {
		id=empId;
		name=empname;
		salary=Empsalary;
		System.out.println("3 arg constructor..");
		
	}
	
	
	public static void main(String[] args) {
		Employee3 e1= new Employee3();
		System.out.println(e1.id+"    "+e1.name+"  "+e1.salary);
		
		Employee3 e2 = new Employee3(876);
		System.out.println(e2.id+"    "+e2.name+"  "+e2.salary);
		
		Employee3 e3= new Employee3(345,"Harika");
		System.out.println(e3.id+"    "+e3.name+"  "+e3.salary);
		
		Employee3 e4=new Employee3(89, "Anusha", 50000);
		System.out.println(e4.id+"    "+e4.name+"  "+e4.salary);
	}
}
