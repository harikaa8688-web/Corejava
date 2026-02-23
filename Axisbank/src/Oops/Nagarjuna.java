package Oops;

public class Nagarjuna extends NageshwaRao{
	
	public void house() {
		System.out.println("Parent House..");	
	}

	public void car() {
		
		System.out.println("Parent car..");
	}
	public  void BMW() {
		
		System.out.println("Parent BMW...");
	}
	public void mall() {
		System.out.println("Parent Mall..");
	}
	public static void main(String[] args) {
		
		Nagarjuna n1= new Nagarjuna();
		n1.house();
		n1.car();
		n1.BMW();
		n1.mall();
		
	}
}
