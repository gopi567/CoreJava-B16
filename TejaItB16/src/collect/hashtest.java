package collect;

public class hashtest {
	
	//if the content is same always hashcode will be same
	//==compares the hashcode
	//.equles compraes the content
	
	public static void main(String[] args) {
		Integer i=10;
		System.out.println(i.hashCode());
		
		String s="java";
		System.out.println(s.hashCode());
		
		String s1="kumar";
		System.out.println(s1.hashCode());
		
		String s2="java";
		System.out.println(s2.hashCode());
		
		System.out.println(s1.hashCode ()==s2.hashCode()); //  s1==s2
		
		System.out.println(s.hashCode()==s2.hashCode());
		
		//java=1234
		//kumar=1234
		//1234=1234=both are same objects
	}

}
