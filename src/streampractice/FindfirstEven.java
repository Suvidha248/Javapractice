package streampractice;

import java.util.Arrays;
import java.util.OptionalInt;


public class FindfirstEven {

	public static void main(String[] args) {
		// From an array of integers, find first even number greater than 10
		int[] numbers= {3,7,9,12,8,15,22};
		OptionalInt even=Arrays.stream(numbers)
			  .filter(n->n%2==0 && n>10)
			  .findFirst();

		System.out.println("First even number > 10 is "+even.getAsInt());
	}

}
