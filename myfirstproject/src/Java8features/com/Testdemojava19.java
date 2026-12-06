
package Java8features.com;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Testdemojava19 {

    public static void main(String[] args) {

        List<String> li = new ArrayList<>();

        li.add("hari");
        li.add("ha");
        li.add("hri");
        li.add("ari");
        li.add("hi");
        li.add("hiiiiiiiiiiiii");

        List<String> li1 = Arrays.asList(
            "haritha", "anusga", "ami",
            "avna", "inkenti", "hari"
        );

        List<String> li2 = li.stream()
                .filter(a -> a.contains("h"))
                .collect(Collectors.toList());

        System.out.println(li2);
    }
}
