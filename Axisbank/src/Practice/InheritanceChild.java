package Practice;

public class InheritanceChild extends InheitanceParent{
	
	public void St() {
		System.out.println("Stanger Things..");
	}
	
	public void AB() {
		System.out.println("Alice in boarderland..");
	}
	
	public void River() {
		System.out.println("Riverdale..");
	}
    public void Spring() {
    	System.out.println("Spring fever...");
    }
    
    public static void main(String[] args) {
		InheritanceChild c= new InheritanceChild();
		
		c.St();
		c.AB();
		c.River();
		c.Got();
		c.TVD();
		c.Wedding();
	}
}
