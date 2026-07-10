package oops;
//methodname same  //but parameters list are different

//->no.of parameters are different  ->if number of numbers are same //datatypes should be different	
public class overloading2 {
	public void text(int id) {
		System.out.println("int parameter::"+id);
		
	}
	public void text(double amt) {
		System.out.println("double::"+amt);    //call the type the parameter will be different but name parameter will be different
		
	}
	public void text(String name) {
		System.out.println("String paramter::"+name);
		
		
	}
	public static void main(String[] args) {
		overloading2 ov1=new overloading2 ();
		ov1.text(12.55);
		ov1.text(12);
		ov1.text("javaaa");
		
	}
	

}
