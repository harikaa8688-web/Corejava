package Loops;

public class BookMyShow09 {

	public void ticketbooking(String catg) {
		if(catg.equals("Platinum")) {
		System.out.println("Your seat allocated to Platinum");
		}else if(catg.equals("Gold")) {
			System.out.println("Your seat allocated to gold");
		}else if(catg.equals("Silver")) {
			System.out.println("Your seat allocated to silver");
		}else {
			System.out.println("Youre seat allocated you normal");
		}
	}
	public static void main(String[] args) {
		
		BookMyShow09 bms1=new BookMyShow09();
		bms1.ticketbooking("Gold");
	}
}
