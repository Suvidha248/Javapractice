package streampractice;

import java.util.List;

public class Missiles {

	public static void main(String[] args) {
		// From given list of missile names, convert all to uppercase,
//		skip 1st 3 and take next 5 unique names and print
		
		List<String> missiles = List.of("Agni", "Prithvi", "BrahMos", "Nirbhay", "Akash", "Trishul", "Pralay", "Astra","sagarika","Prahar");

		missiles.stream()
		        .map(String::toUpperCase)
		        .skip(3)
		        .distinct()
		        .limit(5)
		        .forEach(System.out::println);

	}

}
