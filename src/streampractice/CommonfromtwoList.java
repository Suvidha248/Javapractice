package streampractice;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Set;

public class CommonfromtwoList {

	public static void main(String[] args) {
		// from a two list of fruits,find the common elements and list them in reverse alphabetical order 
		String[] fruits= {"Apple","Banana","Avocado","Mango","Apricot"};
		Set<String> favoriteFruits =Set.of("Mango","Papaya","Avocado");
		
		Arrays.stream(fruits)
			  .filter(favoriteFruits::contains)
			  .sorted(Comparator.reverseOrder())
			  .forEach(System.out::println);
	}

}
