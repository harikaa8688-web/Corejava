package Methods;

public class Methondscalling2 {
	
	public int mobiles() {
		int samsung=1000;
		int oppo=2000;
		int realme=3000;
		int total=samsung+oppo+realme;
		System.out.println("Total Amount of mobiles::"+total);
		int gst=gst("mobiles",total);
		System.out.println("GST amount of mobiles::"+gst);
		int totalwithgst=total+gst;
		System.out.println("Total with GST::"+totalwithgst);
		return totalwithgst;
	}
	public int gst(String catg,int bill) {
		int gstamount;
		if(catg.equals("mobiles")) {	
		 gstamount=(bill*10)/100;
		System.out.println("Mobiles Gst::"+gstamount);
		}else if(catg.equals("Vehicals")) {
			gstamount=(bill*15)/100;
			
		}else {
			 gstamount=(bill*18)/100;
			
		}
		 return gstamount;
	}
     	
	public int Vehicals() {
	 int Bike=7500;
	 int car=7900;
	 int auto=8000;
	 int total=Bike+car+auto;
	 System.out.println("Total Amount of vehicals"+total);
	 int gst=gst("Vehicals",total);
	 System.out.println("Gst amount of vehicals::"+gst);
	 int Totalwithgst=total+gst;
	 System.out.println("Total with Gst::"+Totalwithgst);
	 return Totalwithgst;	
 }
	
	
	public void total() {
		
		int TotalMobilebill=mobiles();
		System.out.println(TotalMobilebill);
		int TotalVehicalsbill=Vehicals();
		System.out.println(TotalVehicalsbill);

	}
	
	public static void main(String[] args) {
		
		Methondscalling2 mc1=new Methondscalling2();
		
		mc1.total();
		mc1.mobiles();
		mc1.Vehicals();
	}
	
	
	
	
}
