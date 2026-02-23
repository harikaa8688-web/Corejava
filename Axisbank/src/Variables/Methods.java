package Variables;

public class Methods {

	public int mobile() {
		System.out.println("Mobile Method");
		return 123;
	}
	
	public int amount() {	
		System.out.println(" Amount Method");
		return 1300;
	}
	
	
	public static void main(String[] args) {
		Methods m1=new Methods();
		
		int MobilePrice=m1.mobile();
		System.out.println("Mobile Price::"+MobilePrice);
		
		int Totalamount=m1.amount();
		System.out.println("Total Amount::"+Totalamount);
		
		int TotalmobilepricewithGST=MobilePrice+500;
		System.out.println("Mobile Price with Gst::"+TotalmobilepricewithGST);
	}
}
