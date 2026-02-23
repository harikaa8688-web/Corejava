package Methods;

public class Methodscalling409 {
	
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
		int	sgstamt=(bill*5)/100;
		 
		 int cgstamt=(bill*3)/100;
		 
		 gstAmount=sgstamt+cgstamt;
		 System.out.println("sgst+cgst Mobiles total gst::"+gstAmount);
		 
		 
		 
		 int discount=(bill*10)/100;
		 
		 int gstdiscount=gstAmount-discount;
			System.out.println("Gst+Discount..::"+gstdiscount);
		 
	}else if(catg.equals("Vehicals")) {
		
		
			int sgstamt=(bill*6)/100;
			int cgstamt=(bill*3)/100; 
			
			  gstAmount=sgstamt+cgstamt;
			System.out.println("sgst+cgst Vehical total gst::"+gstAmount);
			 int discount=200;
			int gstdiscount=gstAmount+discount;
			System.out.println("Gst+Discount..::"+gstdiscount);
			
		}else {
			 
			
			 int sgstamt=(bill*9)/100;
			 
			 int cgstamt=(bill*9)/100;
			 
			  gstAmount=sgstamt+cgstamt;
			  System.out.println("sgst+cgst Your are eligible for 18% gst::"+gstAmount);
			  
			  int discount=10;
				 int gstdiscount=gstAmount+discount;
					System.out.println("Gst+Discount..::"+gstdiscount);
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
		
		Methodscalling409 mc1=new Methodscalling409();
		
		mc1.total();
		
	}
}
