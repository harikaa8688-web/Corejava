package Collections;

import java.util.Stack;

public class Stack21 {

	public void StackTest() {
		
		Stack<String> s= new Stack<String>();
		              s.push("Clark");
		              s.push("Bellamy");
		              s.push("Octavia");
		              s.pop();
		              s.push("jaha");
		              s.pop();
		              s.push("Lexa");
		                       
                   System.out.println("peek element..."+s.peek());  
		              for(String st:s) { 
		            	  System.out.println(st);
		            	  
		            	  
		              }
	}
	public static void main(String[] args) {
		Stack21 s1= new Stack21();
		s1.StackTest();
	}
}
