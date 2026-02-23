package Multi;

public class Uber19 extends Thread {

	public void run() {
		data();
	}
	// which holds the class level lock -- ub
	public static synchronized void data() {
		
		for(int i=0; i<10; i++) {
			System.out.println("Thread id::"+Thread.currentThread().getId());
		}
	}
	 // Data consistency
	public static void main(String[] args) {
		Uber19 u1 = new Uber19(); // u1
		
		Thread t1= new Thread(u1);    //t1-22 - u1
		       t1.start();
		       
		Thread t2 = new Thread(u1);   //t2-23   -u1  
		       t2.start();
		       
		Uber19 u2 = new Uber19();   // u2
		
		Thread t3= new Thread(u2);  // t3-25  -u2
		       t3.start();
		Thread t4 = new Thread(u2);   // t4-26   -u2
		       t4.start();
	}
}
