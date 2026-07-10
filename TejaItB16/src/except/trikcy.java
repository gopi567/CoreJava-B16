package except;

public class trikcy {
	
	public int test () {
		try {
			int i=100;
			 int j=0;
			int k=i/j;
					System.out.println(k);
			System.out.println("try block");
			return 10;
		}catch (Exception e) {
			System.out.println("catch block");
			e.printStackTrace();
			return 20;
		}finally {
			System.out.println("finally block");
			return 30;
			
		}
	}
public static void main(String[] args) {
	trikcy test3=new trikcy();
	System.out.println(test3.test());
	
}

}
