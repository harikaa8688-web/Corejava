package Methods;

public class Shopping310 {

	public int mobiles() {
		int Samsung=1;
		int Iphone=2;
		int realme=3;
		int Oppo=4;
		int total=Samsung+Iphone+realme+Oppo;
		return total;
	}
	
	public void totalbill() {
		
		int mobilesbill=mobiles();
		System.out.println("Mobiles Bill::"+mobilesbill);
	}
	
	public static void main(String[] args) {
		Shopping310 s3=new Shopping310();
		s3.totalbill();	
	}
}