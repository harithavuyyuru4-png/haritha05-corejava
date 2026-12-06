package Java8features.com;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

class Student{
	String name;
	int marks;
	public Student(String names,int marks) {
		this.name=names;
		this.marks=marks;
	}
}

public class Testdemojava16 {

	
	public static void main(String[] args) {
		System.out.println("main method started");
		Function<Student,String>f1=(St)->{
			String grade="";
			if(St.marks>=90) {
				grade="A";
			}
			else if(St.marks>=50) {
					grade="A";
			}
			else if(St.marks>=30) {
						grade="A";
			}else {
				grade="f";
				
			}
					return grade;
					
		};
		Predicate<Student>p1=(St)->St.marks>75;

	
		Consumer<Student>c1=(S)->{
			System.out.println(S.name);
			System.out.println(S.marks);
			System.out.println(f1.apply(S));
		};
		Student s1=new Student("Ravi",78);
		Student s2=new Student("Raj",68);
		Student s3=new Student("Ramu",98);
		Student[] student = {s1, s2, s3};
		for(Student s:student) {
			if(p1.test(s)) {
				c1.accept(s);
			}
		}
		
}
}


	