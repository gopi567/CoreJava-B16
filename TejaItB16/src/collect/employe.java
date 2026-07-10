package collect;

public class employe {
	String name;
	int id;
	int salary;
	
	
	@Override
	public String toString() {
		return "employe [name=" + name + ", id=" + id + ", salary=" + salary + "]";
	}


	public static void main(String[] args) {
		employe e1=new employe();
		e1.id=101;
		e1.name="chintu";
		e1.salary=1233;
		
		System.out.println(e1.id+" "+e1.name+" "+e1.salary);
		System.out.println(e1);
		
		employe e2=new employe();  //object to object shallow copy
		e2=e1;
		System.out.println("e2 ref::  "+e2);
		
		employe e3=new employe();  //variable by variable copying is deep copy
		        e3.id=e1.id;
		        e3.name=e1.name;
		        e3.salary=e1.salary;
		        
		        System.out.println("e3 ref ::  "+e3);
		
	}
	

}
