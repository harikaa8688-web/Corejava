package Metthods2;

  public class C {
	   
	protected  int cid;
	
	protected void cm1() {
		System.out.println("C class cm1 method");
	}
	
	public static void main(String[] args) {
		
		C c = new C();
		System.out.println(c.cid);
		c.cm1();
	}
}

  
  // Public access modifier we can access entire project
  // default access modifies we can access with in the package

  // private access modifies we can access variables and methods only 