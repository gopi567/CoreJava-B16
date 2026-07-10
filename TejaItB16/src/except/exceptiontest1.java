package except;

public class exceptiontest1 {
	//programs--problems--exception //
	
	//arithemetic exception
	public void arithemetic () {
		System.err.println("arithmatic start....");
		try {
			int i =100;
			int j=0;
			int k=i/j;  //infinity
			System.out.println(k);
		}catch (ArithmeticException e) {
			e.printStackTrace(); //it prints the exception
					
		}
		System.out.println("arithemetic end.....");
	}
	
	//if we are trying to perfrom any operation with null value....
	public void nullpointer () {
		System.out.println("nullpointer start...");
		try { //problem
		int i=10;  //local variable
		Integer j=null;
		int k=i+j;
		System.out.println(k);
		}catch (NullPointerException e) { //fixing the problem u-turn
			e.printStackTrace();
		}
		System.out.println("nullpointer end .....");
	}
	
	public void numberformat () {
		System.out.println("number format start ....");
		try {  //problem
		String val="1334a";
		  Integer i=Integer.valueOf(val);   //valueof why it is static method classname. method name is called static method
		  System.out.println(i);
		}catch(NumberFormatException e) {  //fixing the problem u-turn
			e.printStackTrace();   //it prints the exception
		}
		System.out.println("number format end....");

	}
	
	//array index out of bounds
	
	public void interrupt () {
		for (int i=0;i<10;i++) {
			System.out.println(i);
			
			try {
				Thread.sleep(3000);
			}catch (InterruptedException e) { //compipler excution not executed the catch block
				e.printStackTrace();
			}
		}
	}
	
	public static void main(String[] args) {
		exceptiontest1 et1=new exceptiontest1 ();  //object
		//et1.arithemetic ();
		et1.nullpointer();
		 // et1.numberformat();
		//et1.interrupt ();
	}

}



//interview type question

//what is exception 
//Exception is a class
		//Which disturbs the normal flow of the programming execution
		//Once exception occurred the rest of the code does not be executed
		//to handle the exception we use try and catch blocks or by using the throws keyword
       //one try block contiane many catch blocks and one finally block    

//what is the super class of all exception class ---throwable
