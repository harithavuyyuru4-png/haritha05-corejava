package Java8features.com;

import java.util.function.Function;

public class Testdemojava13 {

	public static void main(String[] args) {
		Function<String,Integer>f1=(s)->s.length();
		System.out.println(f1.apply("haritha"));
		Function<Integer,Integer>f2=(i)->i*i*i;
		System.out.println(f2.apply(10));
		Function<String,String>f3=(s)->s.toUpperCase();
		System.out.println(f3.apply("haritha java is simple"));
		Function<Integer,String>f4=(i)->Integer.toString(i).concat("vcube");
		System.out.println(f4.apply(100));
		Function<Integer,Integer>f5=(i)->i*2;
		Function<Integer,Integer>f6=(i)->i*i*i;
		Function<Integer,Integer>f7=f5.andThen(f6);
		Function<Integer,Integer>f8=f5.compose(f6);
		System.out.println(f7.apply(10));
		System.out.println(f8.apply(10));
		
	}

}
