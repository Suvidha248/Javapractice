package streampractice;

import java.util.Arrays;
import java.util.List;

public class Cities {

	public static void main(String[] args) {
		// From a list of city names,select unique cities start with 's', 
//		convert to uppercase,skip first and print in original order
		
		List<String> cities= Arrays.asList("Surat","Shillong","Srinagar","Secundrabad","Surat","Salem");
		cities.stream()
			  .distinct()
			  .filter(s->s.startsWith(s))
			  .map(s->s.toUpperCase())
			  .skip(1)
			  .forEach(System.out::println);
	}

}
