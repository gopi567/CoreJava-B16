package oops;

public class nagachaitnaya extends nagarjuna{
	@Override
	public void car() {
		System.out.println("child farrari car...");
	}
	public static void main(String[] args) {
		nagachaitnaya nc=new nagachaitnaya ();
		nc.car();
		nc.house();
		nc.annapurnaStudio();
		nc.gold();
		nc.land();
		
		System.out.println("============");
		nagarjuna ng=new nagarjuna();
		ng.annapurnaStudio();
		ng.gold();
		ng.house();
		ng.land();
		
		//parent properties share the child 
		//child properties does not share the parent
		//parent as one own bike and child as own bike everybody its can use on there own bike
		//parent class we can include the write the child class
		//nagaswarao class can share both nagarjuna and nagachaitanya
		

		
		
		
		
		}
	}


