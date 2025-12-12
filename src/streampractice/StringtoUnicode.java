package streampractice;

import java.util.Arrays;

public class StringtoUnicode {

	public static void main(String[] args) {
		// for a string extract all characters,skip first 5,take next 10 characters,
//		convert each character to its unicode integer,find distinct values and collect them to integer array
		String sentence="Stream operations are powerful!";
		int[] result=sentence.chars()
				.skip(5).limit(10)
				.distinct()				
				.toArray();
		System.out.println(Arrays.toString(result));

	}

}
