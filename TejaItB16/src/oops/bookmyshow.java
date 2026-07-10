package oops;

public class bookmyshow {
	public void seatbooking () {
		String seat="others";
		
		
		if(seat.equals("silver")) {
			System.out.println("your tickect is silver cag");
		}else if(seat.equals("gold")) {
			System.out.println("your is ticket is gold cag");
			
		}else if (seat.equals("platinum")) {
			System.out.println("your ticket catg is platinum");
			
		}
		else {
			System.out.println("nelaticket");
		}
	}
	public static void main(String[] args) {
		bookmyshow bms=new bookmyshow();
		bms.seatbooking();
	}

}
