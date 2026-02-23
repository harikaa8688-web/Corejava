package Multi;

public class Customer20 {
	
	int bankBal=0;
	public synchronized void withdrae(int withdrawAmount) throws InterruptedException {
		System.out.println("Customer came to withdraw amount....");
	
	   if(bankBal<withdrawAmount) {
		  System.out.println("Sorry sir, we don't have enough amount, please wait");
		  wait();
	   }
	   System.out.println("Customer withdraw amount successfully....");
	   bankBal= bankBal-withdrawAmount;
	}
	
	public synchronized void deposite(int depositeAmount) {
		System.out.println("Customer came to deposite amount...");
		bankBal=bankBal+depositeAmount;
		System.out.println("customer deposite successfully..");
		System.out.println("notifying...........");
		notify();
	}
	
	
}
       
