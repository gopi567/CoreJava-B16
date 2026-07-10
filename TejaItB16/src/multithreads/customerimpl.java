package multithreads;

public class customerimpl {
	public static void main(String[] args) {
		customer c1=new customer();
		Thread t1=new Thread (new Runnable() {
			
			@Override
			public void run() {
				try {
					c1.withdraw("user-1",15000);
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
				
			}
		});
		t1.start();
		Thread t2=new Thread(new Runnable() {
			
			@Override
			public void run() {
				// TODO Auto-generated method stub
				c1.deposite("deposite-user",20000);
				
			}
		});
		t2.start();
	}

}
