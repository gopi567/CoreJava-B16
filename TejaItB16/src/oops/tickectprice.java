package oops;

public class tickectprice {
	
	public void tickects() {
		int tickect=500;
		
		if(tickect>300) {
			System.out.println("normal tickect ");
			
		}else if (tickect>=50 && tickect<100) {
			System.out.println("normal tickect");
		}else if (tickect>=100 && tickect<150) {
			System.out.println("silver");
		}else if(tickect>=150 && tickect<200) {
			System.out.println("glod");
			
	}else if (tickect>=200 && tickect<300 ) {
		System.out.println("platinum");
			
		}
		else {
			System.out.println("no tickects this cost");
		}
	}
	public static void main(String[] args) {
		tickectprice t1=new tickectprice();
		t1.tickects();
	}

}
