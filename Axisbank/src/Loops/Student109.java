package Loops;

public class Student109 {

	public void result(int marks) {
		if(marks>34 && marks<=50) {
		System.out.println("Pass in 3rd class");

	}else if(marks>50 && marks<=75) {
		System.out.println("Pass in 2nd class");
	}else if(marks>75) {
		System.out.println("pass in 1st class");
	}else {
		System.out.println("Student fail..");
	}
			
}
	public static void main(String[] args) {
		Student109 st1=new Student109();
		st1.result(45);	
	
   }
}



	

