package collect;

import java.util.Comparator;

public class basedonname implements Comparator <tataproducts> {

	@Override
	public int compare(tataproducts o1, tataproducts o2) {
	
		return o1.name.compareTo(o2.name);
	}

}
