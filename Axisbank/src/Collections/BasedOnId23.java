package Collections;

import java.util.Comparator;

public class BasedOnId23 implements Comparator<Pedilite23>{

	@Override
	public int compare(Pedilite23 o1, Pedilite23 o2) {
		
		return o1.pid-o2.pid;
	}

}
