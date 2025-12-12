package streampractice;

import java.util.List;
import java.util.Optional;

public class FindNameS {

	public static void main(String[] args) {
		//From given list of names, find any name start with S
		List<String> names=List.of("Alice","Steve","bob","Sandra","Mark");
		Optional<String> namestartwiths=names.stream().filter(n->n.startsWith("S"))
					  .findFirst();
		System.out.println("Name starting with S: "+namestartwiths.get());

	}

}
