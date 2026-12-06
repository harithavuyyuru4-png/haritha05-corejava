package Java8features.com;
@FunctionalInterface
interface In1{
	public abstract void method1();
	
}

public class Testdemo1 {

	public static void main(String[] args) {
		System.out.println("main method started");
		In1 t=()->{
			System.out.println(" method1 started");	
		};
			t.method1();
		

	}

}