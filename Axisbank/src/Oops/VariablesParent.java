package Oops;

public class VariablesParent {

	int id=89;
	public void test() {
		 int id=67;
		
		System.out.println(id);
	}
	
	public static void main(String[] args) {
		VariablesParent vp = new VariablesParent();
		vp.test();
	}
}


