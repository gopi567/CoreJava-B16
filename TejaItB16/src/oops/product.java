package oops;

public class product {     // this is constructor class

	int id;
	String name;   //what is constructor to insilization data
	double price;
	
	public product() {   //constructor should be class name 
		//constructor
		System.out.println("zero arg contructor..");
		
	}
	public product (int i) {
		System.out.println("single arg constructor");
		id=i;
		
		
	}
	public product (int i,String s) {
		System.out.println("two args constructor");
		id=i;
		name=s;
		
				
	}
	public product (int i, String s,double d) {
		System.out.println("three args constructor");
		id=i;
		name=s;
		price=d;
		
	}
	public static void main(String[] args) {
		product t=new product ();
		System.out.println(t.id);
		System.out.println(t.name);
		System.out.println(t.price);
		
		System.out.println("=================");
		
		product t1=new product (54321);
		System.out.println(t1.id);
		System.out.println(t1.name);
		System.out.println(t1.price);
		
		System.out.println("===========");
		
		product t2=new product (87654356,"gopi");
		System.out.println(t2.id);
		System.out.println(t2.name);
		System.out.println(t2.price);
		
		System.out.println("===========");
		
		product t3=new product (876556,"gopi",897.098);
		System.out.println(t3.id);
		System.out.println(t3.name);
		System.out.println(t3.price);
	}
	
	
	
}
