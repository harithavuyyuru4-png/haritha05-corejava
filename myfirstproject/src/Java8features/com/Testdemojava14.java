package Java8features.com;

import java.util.function.Consumer;

public class Testdemojava14 {

	public static void main(String[] args) {
		System.out.println("main methid started");
		Consumer<String>c1=(s)->
		System.out.println("welcome to java 8:mr"+s);
		String s="welcome to java 8:mr\"+s";
		System.out.println(s.toUpperCase());

	c1.accept("srikanth");
	Consumer<Integer>c2=(i)->{
		System.out.println(i*i*i);
	};
	c2.accept(10);
}

		

	}


