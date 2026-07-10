package multithreads;

public class Zomato implements Runnable{
	
	@Override
	public void run() {  //running
		order();
		//dead
	}
	
	public void order () {
		for(int i=0;i<15;i++) {
		
			try {
				Thread.sleep(2000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			System.out.println("order id ::"+Thread.currentThread().getId());
		
		
	}
}
public static void main(String[] args) {
	Zomato z1=new Zomato ();
    Thread t1=new Thread (z1); //born or new
        t1.start();  // runnable
       // t1.start();
}
	

}
