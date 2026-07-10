package Stringhandling;

public class StringTest1{
	public static void main(String[] args) {
		//string-objective type
		//String-class
		//String-immutable class
		//string -characters array- collection of characters
		
		String s1="hemanth";
		System.out.println(s1);
		
		
		char [] ch= {'h','e','m','a','n','t','h'};   //char array
		
		String s3=new String(ch);
		System.out.println(s3);
		
		String s4="java";  //variable-literal
		System.out.println(s4);
		
		String s5=new String("ai");//object--new object
		System.out.println("s5===="+s5);
	}

}
