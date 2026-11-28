package Java8features.com;
interface In4{
	void hello();
}

public class Testdemo4 {

	public static void main(String[] args) {
		In4 i=()->{
			System.out.println("hello guys");
		};
		i.hello();
		

	}

}
