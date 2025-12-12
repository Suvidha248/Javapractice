package streampractice;

import java.util.Arrays;
import java.util.Optional;

public class ReverseandReducetoString {

	public static void main(String[] args) {
		// From a given sentence,extract all words that start with A(any case),
//		convert to lowercase, reverse them, and reduced reversed words into single string with hyphens as seperator
		
		String sentence="Amazing Algorithms Are Always Appreciated";
		String result=Arrays.stream(sentence.split(" "))
			  .filter(w->w.toLowerCase().startsWith("a"))
			  .map(String::toLowerCase)
			  .map(w -> new StringBuilder(w).reverse().toString())
			  .reduce((s1,s2)->s1+"-"+s2)
			  .orElse("");
//			  Creates a new StringBuilder from the String
//
//			  Calls .reverse() on it (returns a StringBuilder)
//
//			  Converts it back to String using .toString()
			  
		
		System.out.println("Reversed words: "+ result);

	}

}
