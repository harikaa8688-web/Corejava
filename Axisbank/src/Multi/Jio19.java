package Multi;

public class Jio19 extends Thread {
	
	@Override
	public void run() {
		System.out.println("Run method..");
	}
     public static void main(String[] args) {
	   Jio19 j = new Jio19();
	   
	   Thread t = new Thread(j);
	          t.start();
	   
   }
}
