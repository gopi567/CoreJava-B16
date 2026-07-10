package Stringhandling;

public class Stringtest2 {
	public static void main(String[] args) {
		//scp means string constant pool
		String s1 ="java"; //literal --scp
		String s2=new String("gopi");  //object -heap
		
		String s3="java";
		String s4="gopi";
		
		
		String s5=new String("java");    
		String s6=new String("gopi");
		
		String s7=new String("lokesh");
		
		//local variables no defalut values 
		String s8=new  String("chandu");
		String s9="chandu";
	
		String a1=new String("ratna");
		String a2="ratna";
		
		String a3="kowshik";
		
		
		
		//==compares the object reference
		
		System.out.println(s1==s2);
		System.out.println(s1==s3);
		System.out.println(s1==s4);
		System.out.println(s1==s5);
		System.out.println(s2==s6);
		System.out.println("==========");
		System.out.println(s8==s9);
		System.out.println("................");
	    System.out.println(a2==a3);
		
		//.equles compares the content -it doesnt  caret about objects are same  or not
		System.out.println(s1.equals(s3));
		System.out.println(s2.equals(s4));
		System.out.println(s3.equals(s5));
		
	}
	

}
