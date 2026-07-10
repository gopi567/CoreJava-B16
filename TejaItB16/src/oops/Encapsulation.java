package oops;
//procted the data we are using the setter and getters
public class Encapsulation { //private can axcess we can axcess only public																									
	public Encapsulation(int accountid, String holdername, int accountNumber, int balance) {
		super();
		this.accountid = accountid;    //THIS . CAN USE instance variable
		this.holdername = holdername;//holdername local variable
		this.accountNumber = accountNumber;
		this.balance = balance;
	}
	public Encapsulation() {
		   //encapsulation new class is unknow class
	}
	//private properties
	private int accountid;
	private String holdername;
	private int accountNumber;
	private int balance;
	
	public int getAccountid() {
		return accountid;
	}
	public void setAccountid(int accountid) {
		this.accountid = accountid;
	}
	public String getHoldername() {
		return holdername;
	}
	public void setHoldername(String holdername) {
		this.holdername = holdername;
	}
	public int getAccountNumber() {
		return accountNumber;
	}
	public void setAccountNumber(int accountNumber) {
		this.accountNumber = accountNumber;
	}
	public int getBalance() {
		return balance;
	}
	public void setBalance(int balance) {
		this.balance = balance;
	}
	
	//public setters and getters
	

}
