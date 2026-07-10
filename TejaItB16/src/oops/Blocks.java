package oops;

public class Blocks {
	public Blocks () {
		System.out.println("constructor");
		
		
	}
	
	public void m1 () {//instance variable
		System.out.println("m1 instance method");
		
	}
	
	public static void m2 () {
		System.out.println("m2 static method");
	}
	{
		//instance blocks
		System.out.println("instance block");
	}
	
	static {//static blocks
		
		System.out.println("static block .....");
	}
	public static void main(String[] args) {
		Blocks b=new Blocks ();  //object
		b.m1();
		b.m2();
		
	}

}
