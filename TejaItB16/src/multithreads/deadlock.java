package multithreads;
//if two object threads are waiting for each other locks
//but wont release the locks both threads
public class deadlock {
public static void main(String[] args) {
	 String lock1="charan";
	 String lock2="arjun";
	 
	 Thread t1=new Thread (new Runnable() {
		
		@Override
		public void run() {
			synchronized (lock1) { //charan
				System.out.println("t1-thread acquried lock1:" +lock1);
				
				synchronized (lock2) { //arjun
					System.out.println("t1-thread acquired lock2 ;"+lock2);
					
				}
				
			}
			
		}
	});
		t1.start();
	 Thread t2=new Thread (new Runnable() {
		
		@Override
		public void run() {
		synchronized (lock2) { //arjun
			System.out.println("t2-thread acquired lock2 :"+lock1);
			System.out.println("t2-thread acquired lock1:"+lock2);
			
		}
			
		}
	});
			 t2.start ();
		
}
}
