package Methods;

public class Methodscalling309 {

	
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
	
	public int gst(String catg,int bill) {
		int gstAmount;
		if(catg.equals("mobiles")) {	
		 //gstamount=(bill*10)/100;
		int	sgstamt=(bill*5)/100;
		 
		 int cgstamt=(bill*3)/100;
		 
		 gstAmount=sgstamt+cgstamt;
		 System.out.println("sgst+cgst Mobiles total gst::"+gstAmount);
		 
	}else if(catg.equals("Vehicals")) {
			//gstamount=(bill*15)/100;
		
			int sgstamt=(bill*6)/100;
			int cgstamt=(bill*3)/100;
			
			  gstAmount=sgstamt+cgstamt;
			System.out.println("sgst+cgst Vehical total gst::"+gstAmount);
		}else {
			 //gstamount=(bill*18)/100;
			
			 int sgstamt=(bill*9)/100;
			 
			 int cgstamt=(bill*9)/100;
			 
			  gstAmount=sgstamt+cgstamt;
			  System.out.println("sgst+cgst Your are eligible for 18% gst::"+gstAmount);
		}
		 return gstAmount;
	}
    
	public void total() {
		
		int TotalMobilebill=mobiles();
		System.out.println("Total Mobile bill::"+TotalMobilebill);
		int TotalVehicalsbill=Vehicals();
		System.out.println("Total Vehical Bill::"+TotalVehicalsbill);

	}
	
	public static void main(String[] args) {
		
		Methodscalling309 mc1=new Methodscalling309();
		
		mc1.total();
		
	}
	
	
	

}
