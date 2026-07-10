package oops;

public class Test1 extends Test2{
	int id ;//declaration
	int i =15;   //initialization
	public void m1() { //instance variable
		System.out.println(id);
		id=20;//initialization
		System.out.println(id);
		
		id=30;//re-initialization
		System.out.println(id );
		id=40;
		System.out.println(id);
		 
		int i=25; //local variable
		System.out.println(i);
		System.out.println(i);
		System.out.println(this.i);
		System.out.println(k);
		System.out.println(super.i);
		
			
	}
	public static void main(String[] args) {
		 Test1 t=new  Test1 ();
		 t.m1();
	}
	
	

}
