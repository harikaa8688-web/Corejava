package Methods;

public class Shopping410 {

	
	public int mobiles() {
		int Samsung=1;
		int Iphone=2;
		int realme=3;
		int Oppo=4;
		int total=Samsung+Iphone+realme+Oppo;
		int gstbill=gst("mobiles", total);
		int totalwithGst=total+gstbill;
		return totalwithGst;
	}
		

	public int fashoin() {
		int shirt=100;
		int tshirt=200;
		int hoodie=500;
		int total=shirt+tshirt+hoodie;
		int gstbill=gst("fashion", total);
		int totalwithGest=total+gstbill;
		return totalwithGest;
		}

	public int gst(String catg,int bill) {
		
		if(catg.equals("mobiles")) {
			int gstamt=(bill*10)/100;
			return gstamt;
		}else {
			
			int gstamt=(bill*18)/100;
			return gstamt;
		}
		
	}
	public void totalbill() {
		
		int mobilesbill=mobiles();
		System.out.println("Mobiles Bill::"+mobilesbill);
		
		//int fashionbill=fashoin();
		 int fashoinbill=fashoin();
		System.out.println("Fashoin::"+fashoinbill);
	}
	
	public static void main(String[] args) {
		Shopping310 s3=new Shopping310();
		s3.totalbill();	
	}
}

