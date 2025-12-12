package streampractice;

import java.util.Arrays;
import java.util.Optional;

public class MaxwordCount {

	public static void main(String[] args) {
		// From given sentence, find the maximun word with its length
		String sentence="Coding with Streams is Excellent and super fun";
		Optional<String> maxword= Arrays.stream(sentence.split(" "))
			  .max((w1,w2)->w1.length()-w2.length());

		System.out.println("Longest word: " +maxword.get()+"("+maxword.get().length()+" characters)");
	}

}
