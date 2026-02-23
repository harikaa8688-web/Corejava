package Multi;

public class CustomerImp20 {
	
	public static void main(String[] args) {
		Customer20 c1= new Customer20();
		
		Thread t1= new Thread(new Runnable() {
			
			@Override
			public void run() {
				
				try {
					c1.withdrae(15000);
				} catch (InterruptedException e) {
					
					e.printStackTrace();
				} 
			}
		});
		 t1.start();
	

	Thread t2 = new Thread(new Runnable() {
		
		@Override
		public void run() {
		
			c1.deposite(20000);
		}
	});
	      t2.start();
    }
  }





