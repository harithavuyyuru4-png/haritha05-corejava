package Java8features.com;

import java.util.function.Predicate;

public class Testdemojava10 {

	public static void main(String[] args) {
		Predicate<Float>p2=(h)->h>=5.6f;
		System.out.println(p2.negate().test(3.2f));
		Predicate<Integer>p1=(t)->t%2==0;
		System.out.println(p1.test(35));
		
				}

}
