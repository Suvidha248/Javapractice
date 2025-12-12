package streampractice;

import java.util.Arrays;
import java.util.Comparator;

public class WordsfromSentence {
//	For given sentence select words starting with 'a' ignoring the case and reverse those words 
//	and order them from shortest to longest and display them with wordcount

	public static void main(String[] args) {
		String sentence="Our Channel provides Amazing Automation content for Java and Selenuim learners and againalso an Awsomeeeeeee professionals";
		String[] word=sentence.split(" ");
//		for(String w:word) {
//			System.out.println(w);
//		}
		Arrays.stream(word)
			  .filter(s->s.toLowerCase().startsWith("a"))
			  .map(s-> new StringBuilder(s).reverse().toString())
			  .sorted(Comparator.comparingInt(String::length))
			  .forEach(w->System.out.println(w+"-"+w.length()));
	}

}
