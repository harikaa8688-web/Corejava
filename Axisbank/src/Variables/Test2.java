package Variables;

public class Test2 {
	
	int id= 22; // instance variable
	
	public int xyz() {
	      int id=25;  // local variable only run first 
	      id=78;
	      
	      this.id=45;
	      this.id=89;
	      
	      System.out.println(id);
	      System.out.println(this.id);// To read the instance variable
	      return 0;
	}
	      
	     public static void main(String[] args) {
	    	 
	    	 Test2 t1=new Test2();
	    	 t1.xyz();
		}
	
	

}
