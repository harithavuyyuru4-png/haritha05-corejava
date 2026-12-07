package javastreamapi;

import java.util.Arrays;
import java.util.List;

public class Testdemostream5 {

	public static void main(String[] args) {
		List<String>names=Arrays.asList("john","jane","hafid","arundathi");
		names.parallelStream().forEach(s->System.out.println(Thread.currentThread()+ "-->" + s));
		
	}

}
