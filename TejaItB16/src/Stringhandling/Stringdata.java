package Stringhandling;

public class Stringdata {
	
	public static void main(String[] args) {
		String s1="java"; //literal
		String s2=new String("java");  //object
		
		StringBuffer sb=new StringBuffer("java");
		
		StringBuilder sbu=new StringBuilder("java");
		
		
		System.out.println(s1);
		System.out.println(s2);
		
		System.out.println(sb); //synchronized
		System.out.println(sbu); //asynchronized
		
	}

}
