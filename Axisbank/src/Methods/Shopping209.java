package Methods;

public class Shopping209 {

	int total;
		
		int billwithtax;
		
		int WithGst;
		
		public int mobiles() {
			int samsung=12000;
			int Iphone=45000;
			 total=samsung+Iphone;
			 billwithtax=tax(total);
			 WithGst=gst(billwithtax);
			return WithGst;		
		}
	
		public int electronics() {
			
			int Laptop=15000;
			int Tv=15000;
			 total=Laptop+Tv;
			 billwithtax=tax(total);
			 WithGst=gst(billwithtax);
			return WithGst;
		}
		
		public int tax(int bill) {
			int withtax=bill+1000;
			return withtax;
		}
		
		public int gst(int withtax){
			int Taxwithgst=withtax+22;
			return Taxwithgst;	
		}
		
		public void Totalbill() {
			
			int Mobilesbill=mobiles();
			System.out.println("Electronics bill::"+Mobilesbill);
			
			int Electronicsbill=electronics();
			System.out.println("Electronic bill::"+Electronicsbill);
			
			int Finalbill=Mobilesbill+Electronicsbill;
			System.out.println("Final bill::"+Finalbill);
		}
		
		public static void main(String[] args) {
			
			Shopping209 s2=new Shopping209();
			s2.Totalbill();
			
		}
		
	}
	


