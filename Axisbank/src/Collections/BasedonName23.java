package Collections;

import java.util.Comparator;

public class BasedonName23 implements Comparator<Pedilite23
> {

	@Override
	public int compare(Pedilite23 o1, Pedilite23 o2) {
		
		return o2.pname.compareTo(o1.pname);
   }
	
}
