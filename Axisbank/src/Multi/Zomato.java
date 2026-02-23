package Multi;

public class Zomato extends Thread {
	
	public void run() {
		// Running--- execution of run method..
		for (int i=0; i<10; i++) {
			
			System.out.println("Thread id:: "+Thread.currentThread().getId());
			
			try {
				Thread.sleep(4000); // waiting state
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	} //  dead -- completion of run method execution 

	public static void main(String[] args) {
		Zomato z=new Zomato();
		
		Thread t= new Thread(z); // born or new -- creating thread object
		       t.start();  // runnable -- stating thread 
		       
		      // t.start()

		     // Thread t2 = new Thread(z);
		              //t2.start();
	}
}
/// when we call start method again the it will shows illigalstateexcepton error