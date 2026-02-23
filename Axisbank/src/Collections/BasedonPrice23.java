package Collections;

import java.util.Comparator;

public class BasedonPrice23 implements Comparator<Pedilite23
> {

	@Override
	public int compare(Pedilite23 o1, Pedilite23 o2) {
		
		return (int) (o1.price-o2.price);
	}

}
