package Methods;

public class MethodsCalling1 {
	
	int total; // Declaration
	
	int totalval=123; // initialization
	
	public int mobiles() {
		int Samsung=15000;
		int Oppo=5000;
		int Google=55000;
		total=Samsung+Oppo+Google;
		return total;
	}
   public int electronics() {
	     int Laptop=55000;
	     int Tv=23000;
	     int tab=60000;
	      total=Laptop+Tv+tab;
	     return total;
   }
	     public void totalbill() {
	    	 
	    	 int Totalmobileprice=mobiles();
	    	 
	    	 int TotalElectronicsPrice=electronics();
	    	 
	    	 int TotalBill=Totalmobileprice+TotalElectronicsPrice;
	    	 System.out.println(TotalBill);
	    	 
	     }
	
	     public static void main(String[] args) {
	    	 
	    	 MethodsCalling1 mc1=new MethodsCalling1();
	    	 mc1.totalbill();
		}
}
	

