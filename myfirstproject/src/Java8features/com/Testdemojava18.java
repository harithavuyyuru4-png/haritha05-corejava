package Java8features.com;

import java.util.function.BiFunction;
import java.util.function.BiPredicate;
import java.util.function.IntPredicate;

public class Testdemojava18 {

	public static void main(String[] args) {
	BiPredicate<Integer,Integer>bp=(i1,i2)->i1*i2%2==0;
	System.out.println(bp.test(9,10));
	IntPredicate bp1=(i)->i%2==0;
	System.out.println(bp1.test(9));
	System.out.println("----------------------------");
	BiFunction<String,String,Integer>bif=(S1,s2)->{
		int i=S1.length()+s2.length();
		return i;
	};
System.out.println(bif.apply("srikanth", "java"));
	}

}
