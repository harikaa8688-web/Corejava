package Except;

public class InsufficienrFundsException extends RuntimeException {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public InsufficienrFundsException(){
		super();  // super constructor 
	}
	
	public InsufficienrFundsException(String s ) {
		super(s);
	}
}


// custom exception

// create exception class 
// create extends to parent exception class
// create zero argument constructor for no detailed message
// create argument constructor for specified detailed message 