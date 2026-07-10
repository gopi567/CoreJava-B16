package collect;

public class arraytest {
	public static void main(String[] args) {
		

	//elements of same type
	int []arr=new int[5];  //fixed size array
	arr[0]=5;
	arr[1]=15;
	arr[2]=25;
	arr[3]=35;
	arr[4]=45;
	//arr[5]=55;
	 
	System.out.println(arr[0]);
	System.out.println(arr[1]);
	System.out.println(arr[2]);
	System.out.println(arr[3]);
	System.out.println(arr[4]);
	
	
	System.out.println("====================");
	
	
	for(int i=0; i<arr.length;i++) {
		System.out.println(arr[i]);
	}
	
	System.out.println("============");
	for(int i:arr) {
		System.out.println(i);
	}
	}


}
