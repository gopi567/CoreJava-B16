package multithreads;

public class uber extends Thread {
	@Override
	
	public void run () {
		order();
		
	}
	public void order() {
		synchronized (this) {
			
		
		for (int i=0;i<15;i++) {
			System.out.println("loop-1 Thread:"+Thread.currentThread().getId());
		}
		}
		  for (int i=0;i<15;i++) {
			  System.out.println("loop-2 Thread:"+Thread.currentThread().getId());
		  }
		
	}
	 
	public static void main(String[] args) {
		uber u1=new uber();
		Thread t1=new Thread (u1);
		t1.start();
		
		Thread t2=new Thread (u1);
		t2.start();
		
		
		Thread t3=new Thread (u1);
		t3.start();
		
		
		
		
		
	}
	

}
