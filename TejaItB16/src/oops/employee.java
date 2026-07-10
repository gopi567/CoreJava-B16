package oops;

public class employee {
	int id;
	String name;
	long salary;
	//java will provide zero arg default constructor
	//if we create argment constructor then java default constructor will override
	
public employee () {
		
		
	}
	
	public employee (int i, String s) {
		id=18;
		name=s;
		
	}
	
	public employee (int id,String name, long salary) {
		super ();
		this.id =id;
		this.name =name;
		this .salary =salary;
		
	}
	public static void main(String[] args) {
		employee t1=new employee (10,"gopi",20000l);
		System.out.println(t1.id);
		System.out.println(t1.name);
		System.out.println(t1.salary);
		
		System.out.println("===========");
		employee t2=new employee (18,"java");
		System.out.println(t2.id);
		System.out.println(t2.name);
				
		
		
		
	}

}
