package collect;

import java.util.HashMap;
import java.util.Hashtable;
import java.util.LinkedHashMap;
import java.util.Map.Entry;
import java.util.TreeMap;
//nithu
public class MapTest {

	public void hashMapTest() {
		//interview lo why keys will same it will override lo hashcode and .equales compares
				//hashamp lo indexs we call  buckets. 
				//doesnot follow the  insertion order
				//hashmap dulipates are not allow why override the values
				//hashmap dulipates keys does  not allow but  values ani allows
				//deflaut size is the 16
		       //map    name
		HashMap<String,String> map=new HashMap<String,String> ();  //instance
		         //key    //value
		map.put("vij123","vijay");
		map.put("gopi123", "gopichandu");
		map.put("adi123", "aditya");
		map.put("gopi123", "gopi");
		map.put("riya134","riyaz");
		map.put("null", "kumar");
		map.put("null", "vishal");
		map.put("abcd", null);
		map.put("klm", null);
		map.put("gop123la", "gopi");
		for(Entry<String, String> entry:map.entrySet()) {
			//System.out.println(entry);
		System.out.println(entry.getKey()+" "+entry.getKey());
		}	
		}
	
	public void linkedhashTest() {  //26/05/26
		//follows in insertion order
		LinkedHashMap<String,String> map=new LinkedHashMap<String,String>();
		map.put("vij123", "vijay");
		map.put("lks", "lokesh");
		map.put("gop123", "gopichand");
		map.put("riy123", "riyaz");
		
		for(Entry<String,String>entry:map.entrySet()) {
			System.out.println(entry);
			
		}
	}
	public void treemapTest() {
		//follows insertion order
		TreeMap<String, String> map=new TreeMap<String,String>();
		map.put("vij123", "vijay");
		map.put("lks", "lokesh");
		map.put("gop123", "gopichand");
		map.put("riy123", "riyaz");
	    map.put("abcd",null); 
		//map.put(null,"kumar");    //it doesnt null keys

		
		for(Entry<String,String>entry:map.entrySet()) {
			System.out.println(entry);

		}
		}
	
	public void hashTableTest() {
		//doesnt follow allow null key & null values
		Hashtable<Integer,String> ht=new Hashtable<Integer,String>();
		ht.put(103, "aa");
		ht.put(104, "bb");
		ht.put(105, "cc");
		//ht.put(106, null);
		//ht.put *(107, null);
		for(Entry<Integer,String>entry:ht.entrySet()) {
			System.out.println(entry);
			
		}
		
	}
	
	public static void main(String[] args) {
		MapTest s=new MapTest();  //object
		//s.hashMapTest();
		//s.linkedhashTest();
		//s.treemapTest();
		  s.hashTableTest();
	}
}
