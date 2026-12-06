package Java8features.com;

import java.util.Scanner;
import java.util.function.Predicate;

public class Testdemojava11 {

	public static void main(String[] args) {
		Predicate<String>p1=(s)->s.length()<=15;
		Scanner sc=new Scanner(System.in);
	System.out.println("enter a string");
	String str=sc.nextLine();
	if(p1.test(str)) {
		System.out.println("your name is valid!!!");
	}else {
		System.out.println("your name is more than 15 characters");
	}
	

	}

}
