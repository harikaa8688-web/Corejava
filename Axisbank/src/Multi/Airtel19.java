package Multi;

public class Airtel19 extends Thread{  // extends thread class
	
	// multi threading
	
	// override the run method
	@Override
	public void run() {
		System.out.println("Run method...");
	}
	
	public static void main(String[] args) {
		Airtel19 a1= new Airtel19(); // we have create object of our custom class
		
		Thread t1 = new Thread(a1);  // we have to create thread class object
		// we are passed our custom object reference into thread class object
		
		t1.start(); // to start the thread we are used start() method from thread class
		
		// then thread will start and calls the run();
	}
}
