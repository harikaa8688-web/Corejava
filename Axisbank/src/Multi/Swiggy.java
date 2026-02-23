package Multi;

public class Swiggy extends Thread {

	// locking mechanism
	public synchronized void run() {
		
		for(int i=0; i<10; i++) {
			System.out.println("Thread id ::"+Thread.currentThread().getId());
		}
	}
	public static void main(String[] args) {
		
		Swiggy s= new Swiggy();  /// object level lock -- s
		
		Thread t1= new Thread(s);
		       t1.start();
		       
		Thread t2 = new Thread(s);
	           t2.start();
		
		Thread t3 = new Thread(s);
		       t3.start();
		
	}
}
// 