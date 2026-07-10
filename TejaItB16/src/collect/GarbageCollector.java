package collect;

public class GarbageCollector {
	public static void main(String[] args) {
		String s5=null;
		String s1="teja";
		String s2="java";
		String s3="stop";
		
		String s4=s2.concat(s3);
		System.out.println(s4);
		
		
		
		//garbage collector will collect un-usable objects...-deamon Thread-os
		//before calling un-usable object it calls finalize();
		
		System.gc();
	}

}
