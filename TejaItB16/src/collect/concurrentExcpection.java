package collect;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

public class concurrentExcpection {
	//when we are trying distrub the data while iteration by doing adding elements or remove 
	//it will throw concurrentmodificationException
	
	public void onmap (){
		Map<Integer,String> map=new ConcurrentHashMap<Integer,String>();
		map.put(101,"aa");
		map.put(102, "bb");
		map.put(103, "cc");
		map.put(104, "dd");
		//map.remove(102);
		for(Entry<Integer, String> entry:map.entrySet()) {
			System.out.println(entry);
			//map.put(105,"ee");
			map.remove(102);
			
			
			
		}
		
		System.out.println("=================");
		for(Entry<Integer,String>entry:map.entrySet()) {
			System.out.println(entry);
			
		}
	}
	
	public void onlist() {
		List<Integer> list =new CopyOnWriteArrayList<Integer>();
		list.add(12);
		list.add(13);
		list.add(14);
		list.add(15);
		list.add(17);
		list.add(18);
		
		for(Integer val:list) {
			System.out.println(val);
			if(val==15) {
				list.add(16);
				
			}
		}
		System.out.println("===========");
		for(Integer val:list) {
			System.out.println(val);
		}
		
	}
	public void onset() {
		Set<Integer> set =new HashSet<Integer>();
		
		set.add(12);
		set.add(13);
		set.add(14);
		set.add(15);
		set.add(17);
		set.add(18);
		
		for(Integer val:set) {
			System.out.println("val");
			if(val==15) {
				set.add(16);
			}
			
		}
		System.out.println("===========");
		for(Integer val:set) {
			System.out.println(val);
		}
	}
	

	
	
	public static void main(String[] args) {
		concurrentExcpection ce=new concurrentExcpection();
		//ce.onmap();
	    //ce.onlist();
	      ce.onset();
	}

}
