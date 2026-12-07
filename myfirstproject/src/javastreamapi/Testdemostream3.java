package javastreamapi;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class Testdemostream3 {

	public static void main(String[] args) {
		List<Integer>numbers=Arrays.asList(10,40,80);
		Optional<Integer> min=numbers.stream()  
				           .min(Integer::compareTo);
		System.out.println(min);

	}

}
