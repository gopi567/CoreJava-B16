package Stringhandling;

public class StringTricky {
	public void m1(String str) {
		System.out.println("string .........");
		
	}
	public void m1(StringBuilder str) {
		System.out.println("this is stringbuilder");
		
	}
	public void m1(StringBuffer str) {
		System.out.println("this is stringbuffer");
		
	}
	public static void main(String[] args) {
		StringTricky s=new StringTricky();
		//s.m1(); // ambiguity
		s.m1("java");
		s.m1("java");
		StringBuilder sb=new StringBuilder("java");
		s.m1(sb);
		
	    StringBuffer sbu=new  StringBuffer("java");
	    
		s.m1(sbu);
		
		
	}

}
