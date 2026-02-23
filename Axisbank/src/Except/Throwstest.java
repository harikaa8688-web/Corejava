package Except;

public class Throwstest {
	
	// Throws declaration will pass the exception to the caller method
	public void m1() throws InterruptedException {
		for (int i=1; i<10; i++) {
			System.out.println(i);
			
			Thread.sleep(3000);
		}
	}
	
	public void m2() throws InterruptedException {
		m1();
	}
	public void m3() throws InterruptedException {
		m2();
	}
	public void m4() throws InterruptedException {
		m3();
	}
	public void m5() {
		try {
			m4();
		} catch (InterruptedException e) {
			
			e.printStackTrace();
		}
		
	}
	public void m6() {
		m5();
	}
	public static void main(String[] args) throws InterruptedException {
		Throwstest t=new Throwstest();
		t.m1();
		// t.m2();
	}

}
