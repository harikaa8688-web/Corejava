package Logicals14;

import java.util.Arrays;
import java.util.List;

public class FindEvenNumbers {
	public static void main(String[] args) {
		
		List<Integer> list= Arrays.asList(10,13,18,15,1,2,4,8,6);
		              list.stream().filter(x->x%2==0).forEach(System.out::println);
	}
	

}
