package oops;

public abstract class nse { // nse means national stock exchange
	//hide the un -necessary data --- abstract methods
	//show the necessary data -- normal methods
	
	//abstract is key word
	//by adding abstract keyword to class we can make class as abstract
	//we can provide implemention for the absract class in child class only
	//it allows abstract methods non abstract methods
	//it allows instance blocks and static blocks
	//we can create constructor for abstract class
	
	//we cant create object of abstract class
	
	public void stockinfo() {
		System.out.println("infosys,tcs,hindalco,zomato,bajaj,jio,mrf,");
	}
	public void ipo () { //   ipo means initial public offering
		System.out.println("blinkit,zepto,flikart,amazon");
		
	}
	public void holidays() {
		System.out.println("aug 15,dec25,may 1st,jan 26....");
	}
	public abstract void brokeragecharges(); //data hiding
	
	public nse() { // constructor should be class name
		//we can create constructor
		
		System.out.println("constructor");
		
		
	}
	{
		System.out.println("instance block");
	}
	static {
		System.out.println("static block...");
	}

}
