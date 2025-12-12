package streampractice;

import java.util.Arrays;
import java.util.OptionalInt;

public class MinStream {

	public static void main(String[] args) {
		// From given sentence with several numbers seperated by spaces, extract all and find min
		String input="45 32 67 89 12 90 5 100";
		OptionalInt min=Arrays.stream(input.split(" "))
		      .mapToInt(Integer::parseInt)
		      .min();
		
		System.out.println("Smallest number is :"+min.getAsInt());

	}

}
