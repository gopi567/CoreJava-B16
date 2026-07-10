package collect;

public class child extends parent{
	
	public void car() {
		System.out.println("carr");
	}
	
	public void house() {
		System.out.println("house");
	}
	
	
	public static void main(String[] args) {
		parent p=new parent();
		p.bike();
		p.house();
		p.land();
		//p.car();
		
		
		System.out.println("=========================");
		
		child c=new child ();
		c.house();
		c.bike();
		c.car();
		c.land();
		
		System.out.println("===========");
		
		//super class ref=child object;
		//we cant access sub class specific methods ..
		parent p1=new parent();
		p1.bike();
		p1.land();
		//p1.car();
		
		
	}
	
	
	
}
