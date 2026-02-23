package streams;

import java.util.Arrays;
import java.util.List;

public class Employeee {
	
	int id;
	String name;
	String dept;
	long salary;
	String location;
	
	public Employeee(int id, String name, String dept, long salary, String location) {
		super();
		this.id = id;
		this.name = name;
		this.dept = dept;
		this.salary = salary;
		this.location = location;
	}

	public void custom(int id,String name,String dept,long salary,String location) {
		
		Employeee e1= new Employeee(108, "Akriti", "CRM", 35000 , "Mumbai");
		Employeee e2= new Employeee(106, "Kritika", "Java", 235000 , "Hyderabad");
		Employeee e3= new Employeee(104, "Sara", "CRM", 135000 , "Banglore");
		Employeee e4= new Employeee(100, "Priya", "AWS", 390000 , "Chennai");
		Employeee e5= new Employeee(101, "Mannat", "SQL", 435000 , "Kolkata");
		Employeee e6= new Employeee(109, "Suhani", "CRM", 95000 , "Mumbai");
		Employeee e7= new Employeee(103, "shyam", "AWS", 23000 , "Banglore");
		Employeee e8= new Employeee(107, "Manoj", "SQL", 32000 , "Chennai");
		Employeee e9= new Employeee(105, "Sandeep", "CRM", 85000 , "Hyderabad");
		
		
		List<Employeee> list= Arrays.asList(e1,e2,e3,e4,e5,e6,e7,e8,e9);
		        
		                list.stream()
		                .filter(f->f.dept.length()==4)
		                .forEach(f -> System.out.println(f));
		
		
	}
}
