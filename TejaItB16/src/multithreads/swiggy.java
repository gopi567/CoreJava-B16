package multithreads;

public class swiggy extends Thread {
	
	@Override
	public void run () {
		order();
		
	}
    //static --class level lock
	public static synchronized void order() {  //t2-17-s1, t1-16-s1,  t3-19-s2,  t4-20-s2
		//t2-17-s1,  t3-19-s2
		
		for(int i=0;i<15;i++) {
			System.out.println("Thread :"+Thread.currentThread().getId());
		}
	}
	public static void main(String[] args) {
		swiggy s1=new swiggy ();  //object level lock
		Thread t1=new Thread (s1);
		t1.start();
		
		Thread t2=new Thread (s1);
		t2.start ();
		
		swiggy  s2=new swiggy ();//object level lock
		Thread t3=new Thread (s2);
		t3.start();
		
		Thread t4=new Thread (s2);
		t4.start ();
		
		
	
	}
	
}
