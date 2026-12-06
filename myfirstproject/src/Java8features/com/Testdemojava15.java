package Java8features.com;

import java.sql.Date;
import java.util.function.Supplier;

public class Testdemojava15 {

	public static void main(String[] args) {
		Supplier<String>s1=()->{
			String s=new String("java is simple");
			return s;
			
		};
Supplier<Date>s2=()->{
	return new Date(12, 7, 8);
	
	
};
System.out.println(s2.getClass());
	}

	
	}


