package collect;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Vector;

public class arrayListTest { 
	//<> -generic-objective types   are the classs
	//E-element type
	
	public void arrayListTest() {
	ArrayList<Integer> a1=new ArrayList<Integer>();
	
		a1.add(10);   //by using the method add
		a1.add(20);
		a1.add(30);
		a1.add(40);    //add is using the add elemnet 
		a1.add(50);
		//a1.add(6,65);
		a1.add(null);   //to allow the null values why because Integer is object type object type default value is null
		a1.add(2,25);
		a1.add(45);
		a1.add(55);
		a1.remove(0);	




		for(int i=0;i<a1.size();i++) {
			System.out.println(a1.get(i));  // by using read
		}
		
		System.out.println("===============");
		
		for(Integer val:a1) {
			System.out.println(val);
			
		}
	
		
		
	}
	public void linkedlisttest() {
		LinkedList<String> l1=new LinkedList<String> ();
		l1.add("sai");
		l1.add("sateesh");
		l1.add("vamsi");          
		l1.add("naveen");
		l1.add("lokesh");
		l1.add("aditya");
        //l1.remove();
        l1.remove(2);
        //l1.remove(3);
       // System.out.println(l1.get(4));
        System.out.println("==========");
        for(String val:l1) {
        	System.out.println(val);
        	
        }
		
	}
	public void vectorTest() {
		Vector<Integer> v=new Vector <Integer>();
		v.add(12);
		v.add(22);
		v.add(32);
		v.add(42);
		for(int val:v) {
			System.out.println(val);
		}
		
		
	}
	
	
	public static void main(String[] args) {
		arrayListTest a1=new arrayListTest();
		//a1.arrayListTest();
		a1.linkedlisttest();
		//a1.vectorTest();
	}

}
