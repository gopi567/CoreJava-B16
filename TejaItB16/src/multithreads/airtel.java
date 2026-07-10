package multithreads;

public class airtel extends Thread{
	
	public void run () {  //next we  have to override run ()
		for(int i=1;i<15;i++) {  //"staticmethod"
		System.out.println("run method...."+Thread.currentThread().getId());
		}
	}
	 public static void main(String[] args) {
		 airtel a=new  airtel();   //need to create class object .
			 Thread t1=new Thread (a) ;//need to create thread class object
			       t1.start ();
			       
			       
			       Thread t2=new Thread (a);
			               t2.start ();
			 
				 
			 }
		
	

}
