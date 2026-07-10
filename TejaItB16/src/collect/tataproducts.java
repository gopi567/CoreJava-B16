package collect;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class tataproducts {
	
	int pid;
	String name;
	int  price;
	public Object id;
	public tataproducts(int pid, String name, int price) {
		super();
		this.pid = pid;
		this.name = name;
		this.price = price;
	}
	@Override
	public String toString() {  //custome logic  
		return "tataproducts [pid=" + pid + ", name=" + name + ", price=" + price + "]";
	}
	public static void main(String[] args) {
	
	
	tataproducts t1=new tataproducts(102,"tata motors",8000);
	tataproducts t2=new tataproducts(101,"tata steel",7000);
	tataproducts t3=new tataproducts(105,"tanishq",7500);
	tataproducts t4=new tataproducts(104,"tcs",9500);
	tataproducts t5=new tataproducts(103,"voltas",8000);
	
	List<tataproducts> list=Arrays.asList(t1,t2,t3,t4,t5);
   // Collections.sort(list);
     //Collections.sort(list, new basedonid());
    // Collections.sort(list, new basedonname());
     //Collections.sort(list, new basedonprice());
     
     
     String property="id";
     if(property.equals("id")) {
    	 Collections.sort(list, new basedonid());
     }else if(property.equals("name")) {
    	 Collections.sort(list, new basedonname());
     }else if (property.contains(property)) {
    	 Collections.sort(list, new basedonprice());
     }
     String orderType="desc";
     if(orderType.equals("desc")) {
    	 Collections.reverse(list);
     }
	
    for(tataproducts obj:list) {
       System.out.println(obj);
    

	}
    

	}
	
	}
	

