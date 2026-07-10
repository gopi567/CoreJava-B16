package oops;
//->if the no.of parameters are same
//and datatyes also same 
//then order should be different
public class overloading3 {
	public void test(int id, String name) {
		System.out.println("int:"+id+"string:"+name);
		//" int static variable"   "id is diamic variable"

	}
	public void test(String name,int id) {
		System.out.println("String:"+name+" int :"+id);
		
	}
	public static void main(String[] args) {
		overloading3 o13=new overloading3 ();
		o13.test(10,"java");
		o13.test("java",18);
		
	}

}
