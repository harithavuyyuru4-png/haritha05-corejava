package Java8features.com;

import java.util.function.Supplier;

public class Testdemojava17 {

	public static void main(String[] args) {
		Supplier<String>s1=()->{
			String otp=" ";
			for(int i=1;i<=6;i++) {
				otp=otp+(int)(Math.random()*10);
			}
			return otp;
		};
System.out.println(s1.get());
	}

}
