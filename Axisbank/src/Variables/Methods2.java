package Variables;

public class Methods2 {
	
	public int mobileprice() {
		System.out.println("Mobile method called");
		return 2000;
	}

	public int electronicsprice() {
		System.out.println("Electronic method called");
		return 67000;	
	}
	public double amount() {
		System.out.println("amount method called");
		return 25.89;
	}
	public float miles() {
		System.out.println("Miles method called");
		return 2.6f;
	}
	public String productName() {
	System.out.println("Product name method called");
	     return "Iphone";
	}
	
	public void something() {
		System.out.println("Somethinf method called");
	}
	
	
	public static void main(String[] args) {
		
		Methods2 m2=new Methods2();
		
		int Totalmobileprice=m2.mobileprice();
		System.out.println("Total Mobile Price::"+Totalmobileprice);
		
		int Totalelectronicsprice=m2.electronicsprice();
		System.out.println("Total Electronic Price::"+Totalelectronicsprice);
		
		double Totalamount=m2.amount();
		System.out.println("Total Amount::"+Totalamount);
		
		float Totalmiles=m2.miles();
		System.out.println("Total Miles::"+Totalmiles);
		
		String TotalProductName=m2.productName();
		System.out.println("Total Product Name::"+TotalProductName);
		
		m2.something();
	
	}
	
}
