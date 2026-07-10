package modifier2;

import modifier1.A;

public class C extends A {

	public static void main(String[] args) {   //protected we can axcess private can not axcess
		 C a=new C();
		a.test();
		System.out.println(a.id);	
	}
	
}

