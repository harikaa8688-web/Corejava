package Variables;

public class Modules1 {
	
	public byte id() {
		return 127;
	}

	public short num() {
		return 16768;
	}
	public int amt() {
		return 877678;
	}
	public long mobile() {
		return 762645362;
	}
	
	public static void main(String[] args) {
		
		Modules1 m1=new Modules1();
		byte v1=m1.id();
		System.out.println(v1);
		
		short v2=m1.num();
		System.out.println(v2);
		
		int v3=m1.amt();
		System.out.println(v3);
		
		long v4=m1.mobile();
		System.out.println(v4);
	}
}
