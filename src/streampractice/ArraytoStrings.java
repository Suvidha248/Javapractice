package streampractice;

import java.util.Arrays;

public class ArraytoStrings {

	public static void main(String[] args) {
		// From an array of integers-> find distinct even numbers>10 and convert result to string 
//		skip first 2 and limit to 3 and collect them into an array
		int[] numbers= {5,12,14,18,20,12,24,26,28,30};
		String[] arr =(String[]) Arrays.stream(numbers)
			  .distinct()
			  .filter(n->n>10&&n%2==0)
			  .skip(2).limit(3)
			  .mapToObj(String::valueOf)
			  .toArray(String[]::new);
		
		System.out.println(Arrays.toString(arr));

	}

}
