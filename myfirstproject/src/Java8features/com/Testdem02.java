package Java8features.com;
@FunctionalInterface
interface In2{
	int addition(int a,int b);
	
}


public class Testdem02 {

	public static void main(String[] args) {
		System.out.println("main method started");
		In2 t=(int a,int b)->{
			int c=a+b;
		return c;
		
		};
		System.out.println(t.addition(100, 200));
		
		

	}

}
