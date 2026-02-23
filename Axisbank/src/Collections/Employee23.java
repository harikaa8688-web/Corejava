package Collections;

public class Employee23 {
	int id;
	String name;
	String city;
	public Employee23(int id, String name, String city) {
		super();
		this.id = id;
		this.name = name;
		this.city = city;
	}
	
	public Employee23() {
		
	}

	public static void main(String[] args) {
		Employee23 e1= new Employee23(10, "Harshi", "Banglore");
		System.out.println(e1.id+"      "+e1.name+"       "+e1.city);
		
		 Employee23 e2=new Employee23();
		 
		            e2.id=102;
		            e2.name="Anusri";
		            e2.city="Hyd";
		            System.out.println(e2.id+"   "+e2.name+"    "+e2.city);
		 Employee23 e3= new Employee23();
		            e3.id=e2.id;
		            e3.name=e2.name;         // deep copy
		            e3.city=e2.city;
		            System.out.println(e3.id+"    "+e3.name+"    "+e3.city);
				 
		Employee23 e4= new Employee23();    // shallow copy
		           e4=e1;
		           System.out.println(e4.id+"    "+e4.name+"    "+e4.city);
	}
}
