package stringpractice;

import java.util.Scanner;

public class TestString {

	public static void main(String[] args) {
		String s="java is super";
		String s1="Hello world";
		
		Scanner input=new Scanner(System.in);
		
		//count of string s
		System.out.println(s.length());
		
		//count of words in s
		System.out.println(s.split(" ").length);
		
		//count occurrence of l in s1
		char c='l';
		int count=0;
		for(int i=0;i<s1.length();i++) {
			if(s1.charAt(i)==c) {
				count++;
			}
		}
		
		System.out.println(count);
		
		// reverse of s
		String reverse="";		
		for(int i=s.length()-1; i>=0; i--) {
			  reverse=reverse+s.charAt(i);
			}
		System.out.println(reverse);
		
		//remove starting and ending spaces
//		System.out.println("Enter your input:");
//		String s3=input.nextLine();
//		System.out.printf("Given input is:%s\n",s3);
//		System.out.println("String after trim");
//		System.out.println(s3.trim());
		
		//reverse each word of given string
		String s4="Java is easy";
		String[] splitword =s4.split(" ");
		for(String rev:splitword) {
			String revword="";
			for(int i=rev.length()-1; i>=0; i--) {
				  revword=revword+rev.charAt(i);
				}
			revword=revword+" ";
			System.out.println(revword);
		}

		
//		change odd words to upper case and even words to reverse
		String s5 = "This is a test String!!";
        String[] split1 = s5.split(" ");
        String result = "";

        for (int i = 0; i < split1.length; i++) {
            String rev = "";

            if (i % 2 == 0) { // odd-positioned (1-based) → uppercase
                result += split1[i].toUpperCase();
            } else { // even-positioned → reverse manually
                for (int j = split1[i].length() - 1; j >= 0; j--) {
                    rev += split1[i].charAt(j);
                }
                result += rev;
            }
            result += " ";
        }

        System.out.println(result.trim());
        
//        count of upper,lower,digit,and special character
        String s6="JavA5is&Su6p%eR";
        int upper=0,lower=0,digit=0,special=0;
        for(int i=0;i<s6.length();i++) {
        	char ch=s6.charAt(i);
        	if(Character.isUpperCase(ch)) {
        		upper++;
        	}
        	else if(Character.isLowerCase(ch)) {
        		lower++;	
        	}
        	else if(Character.isDigit(ch)) {
        		digit++;	
        	}
        	else {
        		special++;
        	}
        }
        System.out.println(upper);
        System.out.println(lower);
        System.out.println(digit);
        System.out.println(special);
        
//        first repeated and first non-repeated character
//        for(int i=0;i<=s4.length();i++) {
//        	for(int j=i+1;j<s4.length();j++) {
//        		if(s4.charAt(i)==s4.charAt(j)) {
//        		}
//        	}
        
       //  create an array with even word characters
        
        String s7 = "Java is easy keka and awesome";
        String[] words = s7.split(" ");
          // 1. Count how many even-positioned words exist
        int counter = 0;
        for (int i = 0; i < words.length; i++) {
            if (i % 2 != 0) { // even word positions (1-based)
                counter++;
            }
        }
            // 2. Create new array with that size
        String[] evenWords = new String[counter];

           // 3. Fill evenWords array
        int index = 0;
        for (int i = 0; i < words.length; i++) {
            if (i % 2 != 0) {
                evenWords[index] = words[i];
                index++;
            }
        }
          // 4. Print result
        System.out.println("Even positioned words:");
        for (String w : evenWords) {
            System.out.print(w);
        }
        
        //   display highest word count word..if word count is same display first occurred word     
        String s8 = "Java is easy keka and awesome";
        String[] wordarray = s8.split(" ");
        for(int i=0;i<=wordarray.length;i++) {
        	for(int j=i+1;j<wordarray.length;j++) {
        		
        	}
        }
        
	}
	

}
