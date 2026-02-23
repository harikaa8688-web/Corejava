package Variables;

public class Product {
	
	String name="Iphone";
	
	static double amt=45900.99;
	
	public static void main(String[] args) {
		
		int prodId=345;
		
		System.out.println(prodId);
		
		Product prod=new Product();  // Object
		System.out.println(prod.name);  // ref.varibale
		
		System.out.println(Product.amt); // classname.variable name
	}

}
