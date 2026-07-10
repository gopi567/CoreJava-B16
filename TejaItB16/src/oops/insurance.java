package oops;

public class insurance {  //method name is same  parameters also same but different in same class
	//calculatepremium method is same int parameters lista same dont variable history
	
	public void caculatepremium(int amount,String history) {
		System.out.println("insuranace"+amount+" "+history);
		
	}
	public void caculatepremium1(int amount,String houseinsurances) {
		 System.out.println("house insurance::"+amount+" "+houseinsurances);
		 
	 }
	public static void main(String[] args) {
		insurance i=new insurance ();
		i.caculatepremium(1000,"General");
	}

}
