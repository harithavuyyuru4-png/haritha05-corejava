package javastreamapi;

import java.util.Arrays;
import java.util.List;

public class Testdemostream1 {

	public static void main(String[] args) {
		List<Integer>numbers=Arrays.asList(1,2,3);
		numbers.stream().map(n->n*n).forEach(System.out::println);
		List<String>names=Arrays.asList("java","spring","css");
		names.stream().map(String::toUpperCase).forEach(System.out::println);
		
	}

}
