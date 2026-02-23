package Practice;

public class AA {
	
	public void m1() {
		System.out.println("Parent m1 method...");
	}
	private void m2() {
		System.out.println("Parent m2 method...");
	}
	public final void m3() {
		System.out.println("Parent m3 method...");
	}
	public static void m4() {
		System.out.println("Parent m4 method...");
	}
  public static void main(String[] args) {
	AA a= new AA();
	a.m1();
	a.m2();
	a.m3();
	a.m4();
	
   }

}
