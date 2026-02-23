package Multi;

public class VI implements Runnable{

	@Override
	public void run() {
		for(int i=0; i<10; i++) {
			System.out.println("Thread Id"+Thread.currentThread().getId());
		}
	}

	public static void main(String[] args) {
		VI v= new VI();
		
		Thread t = new Thread(v);
		       t.start();
		
		Thread t1=new Thread(v);
		       t1.start();
		        
		 Thread t2 = new Thread(v);
		        t2.start();
	}
}
