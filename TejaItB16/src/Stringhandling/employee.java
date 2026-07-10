package Stringhandling;
//final class
public class employee {
	//private & final variable
	private final int id;
	private final String name;
	private final long salary;
	
	
	//to initialize the data 
	public employee(int id, String name, long salary) {
		super();
		this.id = id;
		this.name = name;
		this.salary = salary;
	}
	
	//to read the data -getter
	public int getId() {
		return id;
	}
	public String getName() {
		return name;
	}
	public long getSalary() {
		return salary;
	}

	public static void main(String[] args) {
		employee e=new employee(101, "java", 20000);
		
		//System.out.println(e.getId());
		//System.out.println(e.getName());
		//System.out.println(e.getSalary());
		System.out.println(e.id+" "+e.name+" "+e.salary);
		System.out.println(e.getId()+" "+e.getName()+" "+e.getSalary());
	}
	
	
	

}
