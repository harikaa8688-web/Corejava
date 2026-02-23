package Collections;

public class TypeCasting21 {

	public static void main(String[] args) {
		
		int i=10;      // 
		long l=i;      // implicit type casting
		               // small data type values can convert to  large data type values 
		 
		long l2=500;
		int i2=(int)l2;   // explicit type casting
		                 // by adding long data type values can convert to small data type values
		
		Object obj="Teja it";   
		String s=(String)obj;
		
		
		Object obj1=127;
		byte b=(byte)obj1;
	
		Object obj2=132324;
		short s1= (short)obj2;
		
		Object obj3=12.35;
		double d=(double)obj3;
		
		Object obj4=4.999f;
		float f=(float)obj4;
		
		Object obj5="a";
		char c=(char)obj5;
		
		Object obj6=true;
		boolean b1=(boolean)obj6;
		
	}
}
