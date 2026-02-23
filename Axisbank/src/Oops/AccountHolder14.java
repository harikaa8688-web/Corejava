package Oops;

public class AccountHolder14 {
	
	private String holdername;
	private int accountnum;
	private String ifsc;
	private int balance;
	
	
	public String getHoldername() {
		return holdername;
	}
	public void setHoldername(String holdername) {
		this.holdername = holdername;
	}
	public int getAccountnum() {
		return accountnum;
	}
	public void setAccountnum(int accountnum) {
		this.accountnum = accountnum;
	}
	public String getIfsc() {
		return ifsc;
	}
	public void setIfsc(String ifsc) {
		this.ifsc = ifsc;
	}
	public int getBalance() {
		return balance;
	}
	public void setBalance(int balance) {
		if(balance<0) {
			throw new IllegalStateException("blance cannot be negative");
		}
		this.balance = balance;
	}
	
	
	

}
