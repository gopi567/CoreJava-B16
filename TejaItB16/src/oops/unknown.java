package oops;

public class unknown {
public static void main(String[] args) {
	Encapsulation a=new Encapsulation(101,"gopi",12345,10000);
	Encapsulation aa=new Encapsulation(101,"gopi",12345,10000);
	//System.out.println(a.accountid+" "+a.holdername+" "a.accountnumber+" "a.balance);
	Encapsulation a2=new Encapsulation();
    a2.setAccountid(102);
    a2.setAccountNumber(12345); //  set write operation
    a2.setHoldername("gopi");
    a2.setBalance(2000);
    
    System.out.println(a2.getAccountid());
    System.out.println(a2.getAccountNumber());
    System.out.println(a2.getHoldername());
    System.out.println(a2.getBalance());     // read operation is get method 
    
    
    a2.setBalance(1500);
    a.getBalance();
}
              
              


}
