package Oops;

public class OverLoading3 {
    // if no.of parameters same, then data types different
	// no.of parameters are same and data types also same then order should be different
	public void m1(int id,float miles) {
		System.out.println("id::"+id+"Miles::"+miles);
	}
	
	public void m1(float miles, int id) {
		
		System.out.println("Miles::"+miles+"id::"+id);
	}
	public void m1(char grade, String name) {
		
		System.out.println("Grade::"+grade+"String::"+name);
	}
	public void m1(String name, char grade) {
		
		System.out.println("Name::"+name+"Grade::"+grade);
	}
	public static void main(String[] args) {
		OverLoading3 o3 = new OverLoading3();
		o3.m1(87, 2.5f);
		o3.m1("Harika", 'A');
		o3.m1(5.8f,57);
		o3.m1('B', "Dp");
	}
}
