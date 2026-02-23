package Methods;

public class Shopping610 {
	public int series() {
		int GOT=8;
		int TVD=8;
		int The100=7;
		int ST=5;
		int total=GOT+TVD+The100+ST;
		int gstamt=gst("series",total);
		int gstwithtotal=total+gstamt;
		return gstwithtotal;
	}
	
	public int movies() {
		int pk=200;
		int super30=100;
	    int chichhore=100;
	    int It=200;
	    int total=pk+super30+chichhore+It;
	    int gstamt=gst("movies",total);
	    int gstwithtotal=total+gstamt;
	    return gstwithtotal;
		
	}
	
	public int watches() {
		int Titan=500;
		int fossile=200;
		int Danialwellington=150;
		int Michelkors=100;
		int total=Titan+fossile+Danialwellington+Michelkors;
		int gstamt=gst("watches",total);
		int gstwithtotal=total+gstamt;
		return gstwithtotal;		
	}
	
	public int cloths() {
		int Dior=10;
		int LV=20;
		int cartier=50;
		int cK=70;
		int total=Dior+LV+cartier+cK;
		int gstamt=gst("cloths",total);
		int gstwithtotal=total+gstamt;
		return gstwithtotal;
		
	}
   public int gst(String catg,int bill) {
	   
	   int gstamt=0;
	   
	   if(catg.equals("Series")) {
		    //gstamt=(bill*10)/100;
		    
		    int sgst=(bill*5)/100;
		    int cgst=(bill*5)/100;
		    
		   int  gst5=sgst+cgst;
		   System.out.println(gst5); 
	   }else if(catg.equals("watches")) {
		    //gstamt=(bill*15)/100;
		   
		   int sgst=(bill*7)/100;
		   int cgst=(bill*3)/100;
		    
		   int gst5=sgst+cgst;
		   System.out.println(gst5);
	   }else if(catg.equals("cloths")) {
		   // gstamt=(bill*13)/100; 
		   
		   int sgst=(bill*6)/100;
		   int cgst=(bill*5)/100;
		    
		   int gst5=sgst+cgst;
		   System.out.println(gst5);  
	   }else {
		   //gstamt=(bill*11)/100; 
		   
		   int sgst=(bill*5)/100;
		   int cgst=(bill*5)/100;
		   
		   int gst5=sgst+cgst;
		   System.out.println(gst5); 
	   }
	   return gstamt;
   }
	
   public int cgstsgst(String catg,int bill) {
	   
	   if(catg.equals("series")) {
		   int cgst(bill*5)/100;
		   
	   }
	   
	   
	   
	   
	   
	   
   }
   public int discount(int totalbill) {
	   int discount=0;
	   if(totalbill>5000 && totalbill<10000) {
		    discount=(totalbill*10)/100;
		   
	   }else if(totalbill>10000 && totalbill<50000) {
		   discount=(totalbill*15)/100;
		     
	   }else if(totalbill>50000 && totalbill<75000) {
		    discount=(totalbill*20)/100;
		  
	   }else if(totalbill<75000 && totalbill<100000) {
		    discount=(totalbill*25)/100;
		    
	   }else if(totalbill>100000){
		   discount=(totalbill*30)/100;
		  
	   }else {
		    discount=(totalbill*5)/100;
		    
	   }
	   return discount;
	   
	   
   }
	public void totalbill() {
		
		int totalseries=series();
		System.out.println("series total seasons::"+totalseries);
		int totalmovies=movies();
		System.out.println("Movies total::"+totalmovies);
		int totalwatches=watches();
		System.out.println("Watches price::"+totalwatches);
		int totalcalths=cloths();
		System.out.println("cloths price::"+totalcalths);
		
		int Finalbill=totalseries+totalmovies+totalwatches+totalcalths;
		System.out.println("Total with gst::"+Finalbill);
		
		int totaldiscount=discount(Finalbill);
		System.out.println("Total discount::"+totaldiscount);
		
		int Total=Finalbill-totaldiscount;
		System.out.println("Total bill::"+Total);
	}
	
	public static void main(String[] args) {
		Shopping510 s5=new Shopping510();
		 s5.totalbill();
	}
}



