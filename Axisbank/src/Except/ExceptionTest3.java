package Except;

public class ExceptionTest3 {
	
	public int m1(){
		
		try {
		int i=10;
		int j=0;
		int k=i/j;
		System.out.println("K value ::"+k);
		return 10;
		} catch(Exception e) {
			e.printStackTrace();
			return 20;
		}finally {
			return 30;
		}
		
	}
	public static void main(String[] args) {
		ExceptionTest3 e3= new ExceptionTest3();
		System.out.println("Return value"+e3.m1());
		
	}

}
