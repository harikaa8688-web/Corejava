package Multi;

public class Ola19 extends Thread {
	
	public void run() {
		
		synchronized(this) {
			
		for (int i=0; i<10; i++) {
			System.out.println("Thrrad id ::  "+Thread.currentThread().getId()+" i  :: "+i);
			
		}
		for(int j=11; j<20; j++) {
			System.out.println("Thrrad id ::  "+Thread.currentThread().getId()+"   J  ::  "+j);
		}
	  }
	}
 
	public static void main(String[] args) {
		Ola19 o1= new Ola19();
		
		Thread t1= new Thread(o1);
		       t1.start();
		       
	    Thread t2= new Thread(o1);
		        t2.start();
	}
}

// synchronized block 