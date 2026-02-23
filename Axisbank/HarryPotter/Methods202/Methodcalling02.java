package Methods202;

public class Methodcalling02 {
	
	public void Try(String name) {
		
		System.out.println("Name:     "+name);	
	}
	public void Try1() {
		System.out.println("Without parameter");
		
	}
	public void Try2(int amount, String name,long num) {
		
		System.out.println("Amount:    "+amount+"   Name:   "+name+"  Phone number:   "+num);
	}
	
	public  int mobiles(int id, String name ) {
		
		
		return mobiles(0, null);
	}
	
	
	
	
	
	
	public static void main(String[] args) {
		Methodcalling02 m= new Methodcalling02();
		m.Try("Harry Potter");
		m.Try1();
		
	}
	
}
