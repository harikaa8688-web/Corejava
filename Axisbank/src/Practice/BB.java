package Practice;

public class BB extends AA{
	
	@Override
	public void m1() {
		System.out.println("Child m1 method...");
	}
	@Override
	public void m2() {   // Private methods we can't override
		System.out.println("Child m2 method...");
	}
	@Override
	public void m3() {  // Final methods we can't override
		System.out.println("Child m3 method...");
	}
	@Override
	public void m4() {   // static methods we can't override
		System.out.println("Child m4 method...");
	}
	
   public static void main(String[] args) {
	BB b=new BB();
	b.m1();
	b.m2();
	b.m3();
	b.m4();
   }
}
