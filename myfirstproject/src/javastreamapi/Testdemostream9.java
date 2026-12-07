package javastreamapi;

import java.util.Optional;

public class Testdemostream9 {

	public static void main(String[] args) {



        Optional<String> name = Optional.ofNullable("Haritha");

        if (name.isPresent()) {
            System.out.println("Name is: " + name.get());
        } else {
            System.out.println("Name is not available");
        }
    }
}


	