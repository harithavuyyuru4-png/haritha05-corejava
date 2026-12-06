
package Java8features.com;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Testdemojava20 {

    public static void main(String[] args) {

        System.out.println("Main method started");
        List<Integer>numbers=Arrays.asList(1,2,3,4,5,6);
        int sum=numbers.stream().filter(n->n%2==0).map(i->i*2).reduce(0,Integer::sum);
System.out.println("sum of all values:"+sum);
        List<String> names = Arrays.asList("java", "react", "spring", "mysql");

        List<String> UpdatedNames = names.stream()
                .map(String::toUpperCase)
                .collect(Collectors.toList());

        UpdatedNames.forEach(s -> System.out.println(s));

    }
}