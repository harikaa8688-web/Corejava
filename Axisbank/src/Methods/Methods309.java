package Methods;

public class Methods309 {
	
	public void m1() {
		System.out.println("Zero parameter");
	}
	
	public void m2(int id) {
		System.out.println("one parameter..int Value::"+id);
	}
	
	public void m3(String name) {
		
		System.out.println("One Parameter...string Name::"+name);
	}
	
	public void hope(long value) {
       System.out.println("One paremeter..short Value::"+value);		
	}
	
	public void h1(int i,String s) {
		System.out.println("Two paramenter.."+i+"   "+s);
	}	
	
	public void h2(int a,String t,long k) {
		System.out.println("Three Parameter.."+a+"  "+t+"  "+k);
	}
	
	public void h3(float f,double d,char c,int b) {
		System.out.println("Four Paremeter.."+f+" "+d+"  "+c+" "+b);
	}
	
	
	// in parameters 
	public static void main(String[] args) {
		Methods309 m3=new Methods309();
		m3.m1();
		m3.m2(356);
		m3.m3("Harika");
		m3.hope(1223);
		m3.h1(567, "Anu");
		m3.h2(7438,"Deepika",73567583);
		m3.h3(2.5f,13.55,'A', 23);
	}

}
