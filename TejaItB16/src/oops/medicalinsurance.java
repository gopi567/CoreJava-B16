package oops;

public class medicalinsurance extends insurance{
	
	@Override
	public void caculatepremium(int amount, String medicalHistory) {
		System.out.println("medical insurance"+amount+" "+medicalHistory);
		
	}
	public static void main(String[] args) {
		

	medicalinsurance mi=new medicalinsurance();
	mi.caculatepremium(1000,"Health history");
	
	}
	
}

