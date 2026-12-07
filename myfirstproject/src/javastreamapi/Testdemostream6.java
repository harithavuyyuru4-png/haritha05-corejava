package javastreamapi;

import java.util.Optional;

public class Testdemostream6 {

	public static void main(String[] args) {
		String name=null;
		
		Optional<String>name1=Optional.ofNullable(null);
		System.out.println(name1.orElse("hanshu babuuuuuu"));
	}

}
