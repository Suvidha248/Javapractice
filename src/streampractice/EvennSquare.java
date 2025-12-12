package streampractice;

import java.util.Arrays;

public class EvennSquare {

	public static void main(String[] args) {
//		From an array of integers-> select even ones, square them and print in increasing order and count the no of times it met the criteria
		int[] numbers= {3,6,1,8,5,10,7};
		int count=(int)Arrays.stream(numbers)
			  .filter(n->n%2==0)
			  .sorted()
			  .map(n->n*n)
			  .peek(System.out::println)
			  .count();
		System.out.println("The numbers met the criteria count of: "+count);
	}

}
