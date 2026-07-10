package oops;

public interface phonepe {
	//we can only abstract methods...
	
	public phonepe(){
	//we cant create constructor for interface
	}
	
	{
		//we cant create instance block
	}

	static {
		//we cant create static block
		
	}
	
	public static final int id=20;  //by defualt interface variables are public static final
	//in interface by deafualt methods are public and abstract.
	
	

	
	
	 void ticketBooking ();  //declaration -abstract methods
	 
	 
	 public static void main(String[] args) {
		phonepe ph=new phonepe();  //we cant create object for interface
	}
}
