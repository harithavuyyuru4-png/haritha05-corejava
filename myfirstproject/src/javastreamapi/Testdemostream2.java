package javastreamapi;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Testdemostream2 {

	public static void main(String[] args) {
		List<String>l1=Arrays.asList("A","B","C");
		List<String>l2=Arrays.asList("D","E","F");
		List<String>l3=Arrays.asList("G","H","I");
		List<List<String>>nestedList=Arrays.asList(l1,l2,l3);
		List<String>li=(List<String>) nestedList.stream()
								 .flatMap(List::stream)
								 .collect(Collectors.toList());
		System.out.println(li);
		
	}

}
