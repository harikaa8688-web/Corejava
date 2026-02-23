package Variables;

public class Tests {
	
	public int abc() {
		int a=12;
		a=22;
		System.out.println(a);
		a=89;
		a=45;
		System.out.println(a);
		a=99;
		a=123;
		System.out.println(a);
		return 0;
		
	}

	public static void main(String[] args) {
		
		Tests t1=new Tests();
		t1.abc();
	}
}
