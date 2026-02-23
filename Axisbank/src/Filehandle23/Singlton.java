package Filehandle23;

public class Singlton {
	
	private static Singlton singltonObj =null;
	
	public static Singlton getInstance() {
		if(singltonObj==null) {
			singltonObj= new Singlton();
			
		}
		return singltonObj;
	}
	public static void main(String[] args) {
		
		Singlton s1=Singlton.getInstance();
		System.out.println(s1);
		
		Singlton s2=Singlton.getInstance();
		System.out.println(s2);
		
		Singlton s3=Singlton.getInstance();
		System.out.println(s3);
	}

}
