package collect;

import java.util.Comparator;

public class basedonprice implements Comparator<tataproducts>{

	@Override
	public int compare(tataproducts o1, tataproducts o2) {
	
		return o1.price-o2.price;
	}

}
