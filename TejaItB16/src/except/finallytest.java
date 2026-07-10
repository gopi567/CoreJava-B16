package except;

public class finallytest {

	public void m1() {
		
		try {
			
			int i=100;
			int j=0;
			int k = i/j;
			System.out.println(k);
			System.out.println("try block...");
		}catch(ArithmeticException e) {
			System.out.println("Catch block..");
			e.printStackTrace();
		}finally {
			System.out.println("finally block...");
		}
	}
	public static void main(String[] args) {
		finallytest f = new finallytest();
		f.m1();
	}
}