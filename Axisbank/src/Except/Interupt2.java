package Except;

public class Interupt2 {
	
	public void interupt() throws InterruptedException {
		for(int i=0; i<5; i++) {
			System.out.println(i);
			
			Thread.sleep(5000);
		}
		
	}
    public static void main(String[] args) throws InterruptedException {
	Interupt2 i = new Interupt2();
	i.interupt();
   }
}
