package except;

public class insufficientfundsexception extends RuntimeException {
	
	//no detial message
	public insufficientfundsexception() {
	super();
}
public insufficientfundsexception (String msg) {
	super(msg);   //parent lo una consructor call cheyataniki ante runtime constructor
}
	

}


//steps to create the expection
//1)create the class with the customer exception/
//2)