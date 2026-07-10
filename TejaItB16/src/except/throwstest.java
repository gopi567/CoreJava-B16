package except;

public class throwstest { // throws use not gives the  erros
	
	public void m1 () throws InterruptedException{
		Thread.sleep(2000);   //runtime exception is multiple childs
		System.out.println("m1 method ");
		
	}
	public void m2 () throws InterruptedException{
	System.out.println("m2 method");
	m1();
	
	}
	public void m3 () {
		m1();
	}
	public static void main(String[] args) {
		throwstest tt=new throwstest();
		tt.m1();

}
}
