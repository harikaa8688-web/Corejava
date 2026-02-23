package Filehandle23;

import java.io.Serializable;

public class Customer23 implements Serializable {
	
	int cid;
	String name;
	Long CardNum;
	transient int Cvv;
	static int pin;
	
	public Customer23(int cid, String name, Long cardNum, int cvv, int pin) {
		super();
		this.cid = cid;
		this.name = name;
		this.CardNum = cardNum;
		this.Cvv = cvv;
		this.pin=pin;
		
	}

	@Override
	public String toString() {
		return "Customer23 [cid=" + cid + ", name=" + name + ", CardNum=" + CardNum + "]";
	}

	

}
