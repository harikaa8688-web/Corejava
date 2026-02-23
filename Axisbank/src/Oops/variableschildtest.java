package Oops;

public class variableschildtest extends VariablesParent {
	
	int id=10;
	public void test() {
		
		int id=30;
		System.out.println(id);
		
		System.out.println(this.id);
		
		System.out.println(super.id);
	}

	public static void main(String[] args) {
		variableschildtest vc= new variableschildtest();
		vc.test();
	}
}


//if instance variable name and local variable name is same the it will give 1st preference to local variable 
// if we want to call instance variable then we need to use this key word (this.variable name)


// if current class instance variable and super class instance variable is same them we need to use super key word(super.variable name)