package collect;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.TreeSet;

public class settest {
	//set-it doesnt allow duplicates
	//hash-it doesnt follow insertion order
	
	public void hashtest() {
		HashSet<Integer> hs=new HashSet<Integer>();
		hs.add(12);
		hs.add(16);
		hs.add(18);
		hs.add(19);
		hs.add(null);
		hs.add(21);
		hs.add(18);
		for(Integer val:hs) {
			System.out.println(val);
		}
		System.out.println("=====================");
		
	}
	
	public void linkedhashtest() {
		LinkedHashSet<Integer> hs=new LinkedHashSet<Integer>();
	hs.add(12);
	hs.add(16);
	hs.add(18);
	hs.add(19);
	hs.add(21);
	hs.add(18);
	
	for(Integer val:hs) {
		System.out.println(val);
		
	}
	System.out.println("======================");
	}
	
	public void treehashtest() {
		TreeSet<Integer> hs=new TreeSet<Integer>();
		hs.add(12);
		hs.add(16);
		hs.add(18);
		hs.add(19);
		hs.add(21);
		hs.add(18);
		
		for(Integer val:hs) {
			System.out.println(val);
			
		}
		
		System.out.println("======================");
		}
	

	public static void main(String[] args) {
		settest st=new settest ();
		  st.hashtest();
		  st.linkedhashtest(); 
		  st.treehashtest();
	
			
	}

}
