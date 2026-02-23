package Oops;

public class Nagachaitanya extends Nagarjuna {
	
	public void Bike() {
		System.out.println("Child Bike..");
	}
  
    public void soyu() {
	
	System.out.println("child Soyu..");
   }
@Override
     public void house() {
    	 
    	 System.out.println("child House..");
   }
     public void theater() {
    	 System.out.println("Child theater..");
     }
     
     public static void main(String[] args) {
		Nagachaitanya nc1=new Nagachaitanya();
		nc1.Bike();
		nc1.soyu();
		nc1.house();
		nc1.car();
		nc1.mall();
    	nc1.theater();
	}
     
}

// child can access his own data and parent data if child have same data as parent data then he can only access his own data  