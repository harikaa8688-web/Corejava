package Multi;

public class ATM {
	
	 volatile boolean maintananceMode=false;
	  
	public void transactionprocess() {
		System.out.println("Customer came to transaction process..");
		
		while(!maintananceMode) {
			
		}
		System.out.println("ATM is stopped for maintanance..");
	}
	public void  maintanance() {
		System.out.println("ADMIN changing maintanance mode...");
		maintananceMode=true;
	}
	
	public static void main(String[] args) throws InterruptedException {
		ATM atm= new ATM();
		
		Thread atmTransaction = new Thread(new Runnable() {  // Anonymous
			
			@Override
			public void run() {
			
				atm.transactionprocess();
			}
		});
		atmTransaction.start();
		
		Thread.sleep(4000);
		atm.maintanance();
	}
}
