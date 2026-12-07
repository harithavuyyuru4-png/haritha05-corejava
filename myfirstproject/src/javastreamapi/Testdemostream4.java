package javastreamapi;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Testdemostream4 {

	@SuppressWarnings("unchecked")
	public static void main(String[] args) {
		List<String>sentence=Arrays.asList("hello world","java","stream");
		List<String> words = sentence.stream()
                .flatMap(s -> Arrays.stream(s.split(" ")))
                .collect(Collectors.toList());System.out.println(words);
	}

}
