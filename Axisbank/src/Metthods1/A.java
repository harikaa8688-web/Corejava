package Metthods1;

import Metthods2.C;
import Metthods2.D;

 class A extends C {
	
	protected int id;
	
	protected void  m1() {
		System.out.println("A class m1 method");
	}

	public static void main(String[] args) {
		A a=new A();
		System.out.println(a.id);
		a.m1();
		System.out.println(a.cid);
		a.cm1();
		
		
		B b = new B();
		System.out.println(b.bid);
		b.bm1();
		
		D d= new D();
		System.out.println(d.did);
		d.dm1();
	}
}
