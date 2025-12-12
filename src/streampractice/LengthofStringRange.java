package streampractice;

import java.util.List;

public class LengthofStringRange {

	public static void main(String[] args) {
		// From the list of names, find those with length in range of 4 and 7,
//		remove duplicates, convert to lowercase, print in order
		
		List<String> heroes = List.of("Prabhas", "Mahesh", "Jr NTR", "Balayya", "Mahesh", "Yash", "Prabhas");

		heroes.stream()
				.distinct()
		        .filter(h -> h.length() >= 4 && h.length() <= 7)
		        .map(String::toLowerCase)
		        .sorted()
		        .forEach(System.out::println);

	}

}
