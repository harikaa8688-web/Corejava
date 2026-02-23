package Except;

public class Interrupt {
	public void interupted() {
		System.out.println("interupted start.");
		for(int i=0; i<5; i++) {
			System.out.println(i);
			
			try {
				Thread.sleep(5000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}

		System.out.println("Interupted end.");
	}
	public static void main(String[] args) {
		Interrupt i = new Interrupt();
		i.interupted();			
	}
}
