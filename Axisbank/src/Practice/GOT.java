package Practice;

public abstract class GOT {
	
	public void Stark() {
		System.out.println("Stark houses..");
	}
	public void Lannister() {
		System.out.println("Lannister house..");
	}
	public void Baratheon() {
		System.out.println("Baratheon house..");
	}
	public void Targaryen() {
		System.out.println("Targaryen house..");
	}
	public void Greyjoy() {
		System.out.println("Greyjoy house..");
	}
	
	public GOT() {  // Constructor 
		
	}
	
	{
		System.out.println("Instance blocks");
	}
	
	static{
		System.out.println("static block");
	}
	public static void main(String[] args) {
	
	}

}
