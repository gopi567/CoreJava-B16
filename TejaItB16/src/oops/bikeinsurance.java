package oops;

public class bikeinsurance extends insurance {
	 @Override
	public void caculatepremium(int amount,String accidenthistroy) {
		System.out.println("Bike insurance:"+amount+" "+accidenthistroy);
		
	}
}
