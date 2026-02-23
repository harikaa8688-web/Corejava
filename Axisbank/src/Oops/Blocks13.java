package Oops;

public class Blocks13 {
	
	{                            // Instance block
		System.out.println("Instance block");
	}
	
	static{                   // Static block
		
		System.out.println("Static Block ");
	}
	
	public Blocks13() { // constructor
		System.out.println("Constructor");
	}
	public void m1() {
		System.out.println("Instance method");
	}

	public static void main(String[] args) {
		Blocks13 b= new Blocks13();   // Constructor && instance blocks
		b.m1();
	}
}


// With out object we can not call constructor and instance blocks
// we can call static block with out object 