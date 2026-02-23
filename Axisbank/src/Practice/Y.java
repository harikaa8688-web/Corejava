package Practice;

public class Y extends X{
	
	String name="Harika";
	
	public void M() {
		System.out.println("M method..");
	}
	public void A() {
		System.out.println("A method in child class");
	}
	public static void main(String[] args) {
		Y y=new Y();
		y.M();
		System.out.println(y.name);
		System.out.println(y.id);
		y.h();
		
		X x= new X();
		System.out.println(x.id);
		x.h();
		
		//x.M();        parent object can't access child data
		//System.out.println(a.name);
		System.out.println("================");
		
		X x1=new Y();
	       x1.h();
	       x1.A();
		  // x1.M(); // subclass specific method
		
	}

}
