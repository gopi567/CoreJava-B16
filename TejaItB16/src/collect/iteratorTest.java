package collect;

import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Vector;

public class iteratorTest {
	public void itrTest() {
		
		List<Integer> li=new ArrayList<Integer> ();
		li.add(12);
		li.add(14);
		li.add(16);
		li.add(18);
		li.add(21);
		
		for(Integer val:li) {
			System.out.println(val);
			
		}
		
		System.out.println("===============");
		//arrange into proper sequence and return
		
		Iterator<Integer> itr=li.iterator();
		
		//hasnext() ;  -> it verifies wither the element is present or not
		
		while(itr.hasNext()) {  //condition -true/false
			//12--true 
			System.out.println(itr.next()); //12
			//next ()-> retrives the elements
			
		}
		}
	
	public void listIterTest() {
		//list iterator the data from forward direction to backward direction
		List<Integer>li=new ArrayList<Integer>();
		li.add(12);
		li.add(14);
		li.add(16);
		li.add(18);
		li.add(21);
		
		ListIterator<Integer> listItr=li.listIterator();
		
		
		while(listItr.hasNext()) { 
		
			System.out.println(listItr.next());
			
		}
		
		System.out.println("===============");
		
		while(listItr.hasPrevious()) {
			System.out.println(listItr.previous());
			
		}
		
		}
	public void enumerateTest () {
		//to iterator the lagacy classes
		Vector<Integer> v=new Vector<>();
		v.add(12);
		v.add(14);
		v.add(16);
		v.add(18);
		v.add(21);
		
		Enumeration<Integer> en=v.elements();
		while(en.hasMoreElements()) {
			System.out.println(en.nextElement());
			
		}
				
	}
	
	
	
	public static void main(String[] args) {
		iteratorTest t=new iteratorTest();
		//t.itrTest();
		t.listIterTest();	
		//t.enumerateTest ();
		}
	
	

}
