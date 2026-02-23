package Practice;

public class Variables {   // Class

	
	int id=100; // Instance variable
	
	static int id1=300; 
	
	public void test() {
		
		int id=90;  // Local variable
		System.out.println(id);
		
		System.out.println(Variables.id1);
		
	   System.out.println(this.id);  // this.varibale   
		
	}

	
	public static void main(String[] args) {
		Variables v= new Variables(); // object 	
		
		v.test();
		
		
	}
}
