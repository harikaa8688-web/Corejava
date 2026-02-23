package Variables;

public class VRmall {
	
	public int mobiles() {
		int Iphone=65000;
		int realme=12000;
		int oppo=15000;
		int moto=12000;
		int total=Iphone+realme+oppo+moto;
		return total;	
	}

	public int billsplit() {
		int KFC=500;
		int Burgrking=350;
		int Dominos=860;
		int CornerHouse=300;
		int total=KFC+Burgrking+Dominos+CornerHouse;
		return total;
	}
	 public double movie() {
		 double eko=275.99;
		 double The100=59.88;
		 double Surelytomorrow= 89.50;
		 double total=eko+The100+Surelytomorrow;
		 return total;		  
	 }
			
      public long series() {
    	  long Gameofthrones=8;
    	  long TheOriginals=19;
    	  long From=3;
    	  long total=Gameofthrones+TheOriginals+From;
    	  return total;
    	  
      }
	
	public static void main(String[] args) {
		
		VRmall v1=new VRmall();
		int totalmobilebill=v1.mobiles(); 
		System.out.println("Total Mobiles Bill::"+totalmobilebill);
		
		int totalbillssplit=v1.billsplit();
		System.out.println("Total billssplit::"+totalbillssplit);
		
		double totalmoviebill=v1.movie();
		System.out.println("Total Movie Bill::"+totalmoviebill);
		
		long totalseries=v1.series();
		System.out.println("Total Series::"+totalseries);
		
		int totalbill=totalmobilebill+totalbillssplit;
		System.out.println("Total Bill::"+totalbill);
		
		double totalmoviesbill=totalmoviebill;
		System.out.println("Movies Bill::"+totalmoviesbill);
		
		long totalseriesepisodes=totalseries;
		System.out.println("Series Total Episodes::"+totalseriesepisodes);
		
	}
}
