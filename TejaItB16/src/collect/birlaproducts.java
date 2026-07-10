package collect;

import java.util.ArrayList;
import java.util.List;

public class birlaproducts implements Comparable<birlaproducts> {
	
	int pid;
	String name;
	int Price;
	public birlaproducts(int pid, String name, int price) {
		super();
		this.pid = pid;
		this.name = name;
		Price = price;
	}
	@Override
	public String toString() {
		return "birlaproducts [pid=" + pid + ", name=" + name + ", Price=" + Price + "]";
	}
	@Override
	public int compareTo(birlaproducts o) {
		return this.pid-o.pid;  //comparision //101 102 103 104 105
		//return this.name.compareTo(o.name);
	}

	
public static void main(String[] args) {
	birlaproducts b1=new birlaproducts(103,"idea",200);
	birlaproducts b2=new birlaproducts(104,"pantloons",300);
	birlaproducts b3=new birlaproducts(102,"birlsoft",400);
	birlaproducts b4=new birlaproducts(101,"indriya",500);
	birlaproducts b5=new birlaproducts(103,"ultatech",600);
	
	List<birlaproducts> list=new ArrayList();    //    usinf list creted list
	list.add(b1);
	list.add(b2);
	list.add(b3);
	list.add(b4);
	list.add(b5);
	//collection.sort(list);
	for(birlaproducts obj:list) {
		System.out.println(obj);  //object address
	}
	
	
}


}
