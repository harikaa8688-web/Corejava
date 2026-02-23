package Collections;

public class ArrayTest21 {
	
	public static void main(String[] args) {
		
	 int arr[]=new int[4];  //
	 
	 arr[0]=10;
	 arr[1]=20;
	 arr[2]=30;
	 arr[3]=40;
	 
	 for (int i=0; i<arr.length; i++) {  // for loop
		 System.out.println(arr[i]);
	 }
	 
	 System.out.println("=============================================================");
	 
	 for(int val :arr) {   // for each
		 System.out.println(val);
		 
	 }
	 
	}

}
