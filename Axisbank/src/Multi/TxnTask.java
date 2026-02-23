package Multi;

public class TxnTask extends Thread {
	
	int transactionId;

	public TxnTask(int transactionId) {
		super();
		this.transactionId = transactionId;
	}
	
	@Override
	public void run() {
	System.out.println("Transaction Id::"+transactionId+" is processing......."+Thread.currentThread().getName());
	}

	public static void main(String[] args) {
		
		TxnTask tx1=new TxnTask(101);
		
		Thread t1=new Thread(tx1);
		       t1.start();
		Thread t2= new Thread(new TxnTask(102));
		       t2.start();
		Thread t3=new Thread(new TxnTask(103));
		       t3.start();
		Thread t4=new Thread(new TxnTask(104));
		       t4.start();
		Thread t5=new Thread(new TxnTask(105));
		       t5.start();
		       
		       
		TxnTask tx2 = new TxnTask(106);
		Thread t6=new Thread(tx2);
		       t6.start();
	}
}
