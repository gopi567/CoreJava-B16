package oops;

public class grow extends nse {  // by using the inhiritance
	@Override
	public void brokeragecharges () {
		System.out.println("grow charges are 20 /-");
	}
	
	public static void main(String[] args) {
		grow g=new grow ();
		g.stockinfo();
		g.ipo();
		g.holidays();
		g.brokeragecharges();
	}

}
