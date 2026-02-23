package Oops;

public class FinalTestChild13 extends FinalTestParent13{
	
	 int id=45;
	public void m1() {
		
		System.out.println("parent m1 method");
	}
	
	public void m2() {
		
		id=24;
        System.out.println(id);
	}
	public static void main(String[] args) {
		FinalTestChild13 ft= new FinalTestChild13();
		ft.m1();
		ft.m2();
	}

}

// 