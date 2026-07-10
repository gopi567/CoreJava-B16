package oops;

public class fortest1 {
	//for loop
	//initialization     -int i=10;    i=11;
	//condition   -   i>50
	//execution
	//increment/decrement -- i++;/i--;    i+1;    i-1;
	public void test () {
		//initializatin    condition       increment/decrement
		for (int i=1;   i<=10; i++) {
			System.out.println(i);
		}
		
	}
	
	
	public static void main(String[] args) {
		fortest1 t=new fortest1 ();
		t.test();
	
	}
	

}
