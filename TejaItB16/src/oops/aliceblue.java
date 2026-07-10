package oops;

public class aliceblue extends nse {
	
	@Override
	public void brokeragecharges () {
		System.out.println("grow charges are 15/--");
	}
	
	public static void main(String[] args) {
		aliceblue a=new aliceblue();
		a.stockinfo();
		a.ipo();
		a.holidays();
		a.brokeragecharges();
		
	}

}
