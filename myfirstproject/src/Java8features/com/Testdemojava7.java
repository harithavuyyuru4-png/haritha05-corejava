package Java8features.com;
interface In7{
void method1();
}
@FunctionalInterface
interface In8 extends In7{
	
}

public class Testdemojava7 {

	public static void main(String[] args) {
		System.out.println("main method");
		In8 i=()->System.out.println("!!!!!good day it is");
		i.method1();

	}

}
