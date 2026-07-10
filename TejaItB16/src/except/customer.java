package except;

public class customer {
	int balance=500;
	
	public void fundstransfer (int bill) {
		if(balance>bill) {  //condition
			System.out.println("transaction success......");
		}else {
			System.out.println("transaction failed....");
			//throw new insufficientfundsexception();
			throw new insufficientfundsexception("add funds....");
		}
	}
	public static void main(String[] args) {
		customer c=new customer(); //object
		c.fundstransfer(1200);
	}

}
