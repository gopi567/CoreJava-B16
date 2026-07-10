package multithreads;

public class Jio extends Thread {
	@Override
	
	public synchronized void run() { // t1-16       t2-16
		//allows only one thread at a time
		//t2-17
		
		for(int i=0;i<15;i++) {
		System.out.println("Thread id::.."+Thread.currentThread().getId());
		
		}
	}
	public static void main(String[] args) {
		Jio j1=new Jio ();
		Thread t1=new Thread (j1);
		t1.start();
		
		Thread t2=new Thread (j1);
		t2.start();
		
		Thread t3=new Thread (j1);
		t3.start ();
		
		
	}
}
