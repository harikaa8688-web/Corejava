package Except;

public class Number17 {
	
	public void NumberFormat() {
		System.out.println("Number Format start...");
		
		try {
			
		String s="1234abc";
		Integer val=Integer.valueOf(s);  /// converting string value into integer value
		
		System.out.println(val);
		
		}catch(NumberFormatException e) {
			e.printStackTrace();
		}
		
		System.out.println("number format end....");
		
	}
     public static void main(String[] args) {
	  Number17 n = new Number17();
	  n.NumberFormat();
  }
}
