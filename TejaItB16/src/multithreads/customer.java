package multithreads;

public class customer {
	int bankbal=5000;
	
	public synchronized void withdraw(String user,int WithdrawAmt) throws InterruptedException {  //hemanth,15000;
		System.out.println("welcome to withdraw ::"+user);
		if(bankbal<WithdrawAmt) {
		System.out.println("sorry sir..we dont have enough balance");
		System.out.println("please wait sir...untill new desposite");
		wait();
		
	}
	bankbal=bankbal-WithdrawAmt;
	System.out.println("successfully withdraw user::"+user+"withdrawamt::"+WithdrawAmt);


}
	public  synchronized void deposite(String user,int depositeAmt) {
		System.out.println("welcome to you deposite::"+user);
		bankbal=bankbal+depositeAmt;
		System.out.println("sucessfully deposite user ::"+user +"depositeamt"+depositeAmt);
		System.out.println("notifying.....");
		notify();//to remove single thread from waiting state
		//notify(); to remove the all threads from waiting state
	}
	

}
