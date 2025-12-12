package streampractice;

import java.util.Arrays;
import java.util.List;

public class First4Unique {

	public static void main(String[] args) {
		// Remove duplicates and print first 4 unique numbers
		List<Integer> numbers=List.of(5,2,2,5,8,2,9,4,1,1);
		Object[] arr= numbers.stream()
			   .distinct()
			   .limit(4)
			   .toArray();
		System.out.println(Arrays.toString(arr));

	}

}
