package multithreads;

public class anonymus {
	public static void main2(String[] args) {
		Runnable r1=new Runnable() {
			
			@Override
			public void run() {
				for(int i=1;i<15;i++) {
					System.out.println("thread::"+Thread.currentThread().getId());
				}
				
			}//inner type
		};
		r1.run();
	}
	
	public static void main(String[] args) {
		Thread t1=new Thread(new Runnable() {
			
			@Override
			public void run() {
				for(int i=1;i<15;i++)  {
				System.out.println("Thread ::"+Thread.currentThread().getId());
				}
			}
		});
		t1.start();
	}
}




