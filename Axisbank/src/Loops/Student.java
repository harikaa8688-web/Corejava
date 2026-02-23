package Loops;

public class Student {
	
	public void result(int marks) {
		if(marks>85) {
			System.out.println("Student pass..");
		}else {
			
			System.out.println("Student Fail..");
			}
		}
	
	public static void main(String[] args) {
		Student s1=new Student();
		s1.result(87);
		
	}
}
