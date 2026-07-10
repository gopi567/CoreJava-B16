package oops;

public class Abhibus implements phonepe {
	@Override
	public void ticketBooking () {
		String from="vijayawada";
		String to="hyderabad";
		String passangername="gopi";
		int age =22;
		
		System.out.println("from"+from);
		System.out.println("to"+to);
		System.out.println("passangername"+passangername);
		System.out.println("int"+age);
		
		
		
	}
	public static void main(String[] args) {
		Abhibus ab=new Abhibus();  //object
		ab.ticketBooking();
	}
	

}
