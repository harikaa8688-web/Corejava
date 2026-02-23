package Except;

public class Nullpointer17 {
	
	
	public void Nullpointer() {
		System.out.println("Null pointer start..");
		try {
		Integer i=null;
		int j=20;
		int k=i+j;
		System.out.println(k);
		
		}catch(NullPointerException e) {
			e.printStackTrace();
			
		}
		System.out.println("Null pointer end..");
	}
	public static void main(String[] args) {
		Nullpointer17 n = new Nullpointer17();
		n.Nullpointer();
	}

}
