package collectionspractive;

import java.util.*;

public class TestList2 {

	public static void main(String[] args) {
		// Print prime numbers upto 50
		List<Integer> prime=new ArrayList<>();
		for(int i=2;i<=50;i++) {
			boolean isprime=true;
			for(int j=2;j<=i/2;j++) {
				if(i%j==0) {
					isprime=false;
				}
			}
			if(isprime) {
				prime.add(i);
			}
		}
		System.out.println(prime);
		
//		create an array from list and print array
		List<Integer> numbers=Arrays.asList(4,9,8,5,0,10);
		 Integer[] arr = numbers.toArray(new Integer[0]);
		 System.out.println(Arrays.toString(arr));
		 
//		 delete elements of list1 from list2
		 List<Integer> l1=Arrays.asList(4,9,8);
		 List<Integer> l2=new ArrayList<>(Arrays.asList(4,1,9,4,8,0,5,1,8,6));
		 l2.removeAll(l1);
		 System.out.println(l2);
//		 print position of an element
		 System.out.println(l2.indexOf(5));
		 
//		 reverse of a list
		 
		 List<Integer> rev=new ArrayList<>();
		 for(int i=numbers.size()-1;i>=0;i--) {
			 rev.add(numbers.get(i));
		 }
		 System.out.println(rev);
		 
//		 sort list(4,1,9,4,8,0,5,1,8,6) in asc and desc
		 
		 List<Integer> asc=new ArrayList<>(Arrays.asList(4,1,9,4,8,0,5,1,8,6));
		 for(int i=0;i<asc.size();i++) {
			 for(int j=i+1;j<asc.size();j++) {
				 if(asc.get(i)>asc.get(j)) {
			            int temp = asc.get(i);
			            asc.set(i, asc.get(j));
			            asc.set(j, temp);
				 }
			 }
		 }
		 System.out.println(asc);
		 
		 List<Integer> desc=new ArrayList<>(Arrays.asList(4,1,9,4,8,0,5,1,8,6));
		 for(int i=0;i<desc.size();i++) {
			 for(int j=i+1;j<desc.size();j++) {
				 if(desc.get(i)<desc.get(j)) {
			            int temp = desc.get(i);
			            desc.set(i, desc.get(j));
			            desc.set(j, temp);
				 }
			 }
		 }
		 System.out.println(desc);
		 
//		 first non-repeating character
		 List<Integer> l4=new ArrayList<>(Arrays.asList(4,1,9,4,8,0,5,1,8,6));

		 for (int i=0;i<l4.size();i++) {
			 int count=0;
			 int num=l4.get(i);
			for (int j=0;j<l4.size();j++) {
				if(num==l4.get(j)) {
					count++;
				}
			}
			if(count==1) {
				System.out.println(num);
				break;
			}
		}
		 
	}

}
