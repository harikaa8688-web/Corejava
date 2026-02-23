package Except;

public class Arrayindex17 {

	public void arryindex() {
			System.out.println("Array indect start....");
			try {
			int arr[] = new int[4];
	
			 arr[0]=10;
			 arr[1]=20;
			 arr[2]=30;
			 arr[3]=40;
			// arr[4]=50;
			 
			 System.out.println(arr[0]);
			 System.out.println(arr[1]);
			 System.out.println(arr[2]);
			 System.out.println(arr[3]);
			 System.out.println(arr[4]);
			} catch(ArrayIndexOutOfBoundsException e) {
				e.printStackTrace();
			  }
			
			System.out.println("Array indect ends....");
		}
	public static void main(String[] args) {
		Arrayindex17 a = new Arrayindex17();
		a.arryindex();
	}

}
