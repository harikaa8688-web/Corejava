package Variables;

public class VariablesTypes {

	String name="Harika T";
	
	public static void main(String[] args) {
		
		int prodid= 678;
		System.out.println(prodid);
		
		VariablesTypes v1=new VariablesTypes();    // Objective
		System.out.println(v1.name);           // ref.varibale
		
		
		Product p1=new Product();  
		System.out.println(p1.name);
		
		
		System.out.println(Product.amt);    // Class name. variable
	}
	
}
