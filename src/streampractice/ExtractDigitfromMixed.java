package streampractice;

import java.util.Optional;

public class ExtractDigitfromMixed {

	public static void main(String[] args) {
		// From a given string with mixed digits and letters, extract digit and find sum of all digits
		String input="a1b2c3d4e5";
		int sum = input.chars()
                .filter(Character::isDigit)
                .map(c -> c - '0')
                .reduce(0, Integer::sum);
		System.out.println("Sum of digits: "+ sum);

	}

}
