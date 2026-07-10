package oops;

public class shopping {
//	caSH
	public void payment (int amount,String payment) {
		System.out.println("amount"+amount+"paymenttype"+payment);
	}
	//upi
	public void payment (int amount,String paymenttype,String upiid) {
		System.out.println("amount"+amount+"paymenttype"+paymenttype);
		
	}
	//card
	public void payment (int amount,String paymenttype,long cardnum) {
		System.out.println("Amount"+amount+"paymenttype"+paymenttype);
	}
	public static void main(String[] args) {
		shopping s=new shopping ();
		s.payment(500,"cash");
		s.payment(1000,"upi","123456789@gg");
		s.payment(2000,"card","145679879l");
		
	}
		
	}
	
