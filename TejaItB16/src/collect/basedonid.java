package collect;

import java.util.Comparator;

public class basedonid implements Comparator<tataproducts> {

	@Override
	public int compare(tataproducts o1, tataproducts o2) {
		
		return o1.pid-o2.pid;
	}

		
	

}
