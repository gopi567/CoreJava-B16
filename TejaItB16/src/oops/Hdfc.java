package oops;

public class Hdfc extends Cred {
	
	public void moneyTransafer() {
		System.out.println("hdfc money transafer");
	}
	@Override
	public void upipay() {
		System.out.println("hdfc upipay");
		
	}
	
	public void cheques() {
		System.out.println("hdfc cheques");
		
	}
	
public static void main(String[] args) {
	Hdfc h=new Hdfc();
	h.moneyTransafer();
	h.upipay();
	h.cheques();
	h.shopping();
	h.creditScore();
	h.paymentprocess();
	
}

}
