package Collections;

public class Student23 implements Cloneable {
	
	int id;
	String name;
	
	public static void main(String[] args) throws CloneNotSupportedException {
		
		Student23 s1= new Student23();
		          s1.id=20;
		          s1.name="Deepika";
		System.out.println(s1.id+"    "+s1.name);
		
		Student23 s2= (Student23) s1.clone();
		System.out.println(s2.id+"    "+s2.name);
		
		System.out.println(s2.getClass());
	}

}
// clone is copy of an object

// clone implements with Cloneable interface 