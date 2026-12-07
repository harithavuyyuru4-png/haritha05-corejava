package javastreamapi;

import java.util.Optional;

class Employee{
	String email;
	public Optional<String>getEmail(){
		return Optional.ofNullable(email);
		
	}
}

public class Testdemostream7 {

	public static void main(String[] args) {
		Optional<String>name1=Optional.ofNullable(null);
		System.out.println(name1.orElse("hanshithaaa"));
		Employee emp=new Employee();
		System.out.println(emp.getEmail().orElse("@abcgmail.com"));

	}

}
