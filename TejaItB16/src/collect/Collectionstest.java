package collect;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Collectionstest {
		public void list() {
			List<Integer> list=new ArrayList<Integer>();
			list.add(12);
			list.add(16);
		     list.add(18);
			list.add(19);
			list.add(null);
			list.add(21);
			list.add(18);
			
			Collections.sort(list);
			Collections.reverse(list);
			
			
			for(Integer val:list) {
				System.out.println(val);
			}
			Collections.unmodifiableList(list);
			List<Integer> synclist=Collections.synchronizedList(list);
			Set<Integer> set=new HashSet<Integer> ();
			Set<Integer> syncSet=Collections.synchronizedSet(set);
			
			HashMap<Integer,String> map=new HashMap<Integer,String>();
			Map<Integer,String>   synchMap=Collections.synchronizedMap(map);
			
			List<Integer> list2=Arrays.asList(12,14,15,16,17,18);
			
			Integer arr[]= {12,13,14,15,16,10,19};
			List<Integer> list3=Arrays.asList(arr); //converts array list into
			
			Object[] arr2=list3.toArray();   //convert list to array
			
			
			
			
			
			
			
			
			
		}
}
