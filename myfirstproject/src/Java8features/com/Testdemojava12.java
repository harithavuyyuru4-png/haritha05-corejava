package Java8features.com;

import java.util.function.Predicate;

public class Testdemojava12 {

	public static void main(String[] args) {
		String[]names= {"virat","kohli","anius","anitha","haritha","kiran","bhargav"};
		Predicate<String>p1=(s)->s.contains("t");
		for(String name:names) {
			if(p1.test(name)) {
			System.out.println(name);
				
			}
		}
	}
}

