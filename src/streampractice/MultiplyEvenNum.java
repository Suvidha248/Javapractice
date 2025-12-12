package streampractice;

import java.util.List;

public class MultiplyEvenNum {

	public static void main(String[] args) {
		// From given list of integers, filter even >5 and multiply together and print result
		List<Integer> numbers=List.of(2,3,6,8,10,1,4);
		System.out.print("Qualifying numbers: ");
		int result=numbers.stream()
			   .filter(n->n%2==0 && n>5)
			   .peek(n->System.out.print(n+","))
			   .reduce((n1,n2)->n1*n2)
			   .orElse(null);
		System.out.println();
		System.out.println("Product of Qualifying numbers: "+result);

	}

}
