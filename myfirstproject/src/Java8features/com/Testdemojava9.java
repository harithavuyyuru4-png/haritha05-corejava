package Java8features.com;
interface In9{
	void method1();
	void method2();
}

public class Testdemojava9 {

	public static void main(String[] args) {
		In9 i=new In9() {

			@Override
			public void method1() {
				System.out.println("mathod1 called");
				
			}

			@Override
			public void method2() {
				System.out.println("method2 called");
				
			}
			
		};
		
i.method1();
i.method2();
	}

}
