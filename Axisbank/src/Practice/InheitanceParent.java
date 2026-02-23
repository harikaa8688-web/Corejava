package Practice;

public class InheitanceParent extends InheritanceGrandparent {
	
	public void Got() {
		
		System.out.println("Game fo thrones...");
	}
	
	public void The100() {
		System.out.println("The 100 series..");
	}

	public void TVD() {
		System.out.println("The Vampire Dairies..");
	}
	public void originals() {
		System.out.println("The Originals..");
	}
	
	public static void main(String[] args) {
		
		InheitanceParent p= new InheitanceParent();
		p.Got();
		p.The100();
		p.TVD();
		p.originals();
		p.manipulated();
		
		
	}
}
