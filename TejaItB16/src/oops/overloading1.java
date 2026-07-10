package oops;    //this is compiler item ploymorphism

public class overloading1 {   //methodname same but parameters liast are different in same class

//->no.of parameters are different  ->if number of numbers are same //datatypes should be different	
	public void test() {  //method
		System.out.println("zero arg ...");  //public axccessmodifier,void returntype,test-method
	}
	public void test(int id) {
		System.out.println("single arg ....."+id);
		
		
	}
	
	public void test(int id, String name) {  //it tries only types
		System.out.println("two argss.."+id+" "+name);
		
	}
	public static void main(String[] args) {
		overloading1 ov1=new overloading1 ();
		ov1.test();
		ov1.test(10);
		ov1.test(15,"java");
		
	}

}
