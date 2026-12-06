package Java8features.com;
interface In6{
	public int hello(String s);
	
}

public class Testdemo6 {

	public static void main(String[] args) {
		In6 i=s->{return s.length();};
		System.out.println(i.hello("java is simple"));
		

	}

}
