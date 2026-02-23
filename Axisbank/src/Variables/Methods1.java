package Variables;

public class Methods1 {

	public byte id() {
		return 127;
	}
	
	public short num() {
		return 3455;	
	}
	public int amt() {
	return 746736;
	}
	public long mobile() {
		return 2764728232839l;
	}
	public double balance() {
		return 2637246;
	}
	public float miles() {
		return 22.5f;
	}
	public char grade() {
		return 'H';
	}
	public boolean areyouIndian() {
		return true;
	}
	
	public static void main(String[] args) {
		
		Methods1 m1=new Methods1();
		byte val=m1.id();
		System.out.println(val);
		
		short va11=m1.num();
		System.out.println(va11);
		
		int va12=m1.amt();
		System.out.println(va12);
		
		long va13=m1.mobile();
		System.out.println(va13);
			
		double va14=m1.balance();
		System.out.println(va14);
		
		float Va14=m1.miles();
		System.out.println(Va14);
		
		char va15=m1.grade();
		System.out.println(va15);
		
		boolean va16=m1.areyouIndian();
		System.out.println(va16);
		}
	}
	

