package Except;

public class ExceptionTest1 {
	
	public void arithmetic() {
		System.out.println("Arithmetic start....");
		
		try {
		int i=100;
		int j=0;
		int k=i/j;
		System.out.println(k);
		}catch(ArithmeticException e) {
			e.printStackTrace();   // it prints the exception
		}
		
		System.out.println("arithmetic end..");			
	}
	
	
	public static void main(String[] args) {
		ExceptionTest1 et=new ExceptionTest1();
		et.arithmetic();
	}

}
   