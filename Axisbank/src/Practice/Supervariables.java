package Practice;

public class Supervariables {
	
   
	public int h1() {      // Instance method
	     int  a=100;
	     int b=200;
	     int total=a+b;      // local variables
	     return total;    
	}
	
	public static int h2() { /// static method
		int c=19;
		int d=20;
		int total=c+d;
		return total;
	}


	public static void main(String[] args) {
		Supervariables s= new Supervariables();  // object 
		
		int h=s.h1();
		System.out.println(h);
	
		System.out.println(Supervariables.h2());	
	}
}
