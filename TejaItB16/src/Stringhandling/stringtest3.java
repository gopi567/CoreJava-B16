package Stringhandling;

public class stringtest3 {
	
	String s="yourjavastop";
	public static void main(String[] args) {
		String s="YourJavaStop";
		System.out.println(s.length());
		System.out.println(s.charAt(5));
		System.out.println(s.compareTo("java"));
		System.out.println(s.concat("java"));
		System.out.println(s.endsWith("o"));
		System.out.println(s.equals("YourJavaStop"));
		System.out.println(s.equalsIgnoreCase("Yourjavastop"));
		System.out.println(s.hashCode());
		System.out.println(s.indexOf("u"));
		System.out.println(s.indexOf("urj"));
		String s2="  ";
		System.out.println(s2.isBlank());
		System.out.println(s2.isEmpty());
		System.out.println(s.replace('a', 'k'));
		System.out.println(s.startsWith("k"));
		char [] ch=s.toCharArray();
		System.out.println(ch);
		System.out.println(s.toUpperCase());
		System.out.println(s.toLowerCase());
		System.out.println(s.split(s));
		String s3 ="Your java Stop";
		String [] arr=s3.split(" ");
		for(String word:arr) {
			System.out.println(word);
			
		}
		
	}
}
