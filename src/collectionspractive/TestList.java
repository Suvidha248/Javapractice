package collectionspractive;

import java.util.*;

public class TestList {

	public static void main(String[] args) {
		
//		Print sum and avg of numbers in given list (4,5,0,9,8,10)
//		sum of elements:36
//		Avg of elements:6
		
		ArrayList<Integer> al=new ArrayList<>(Arrays.asList(4,5,0,9,8,10));
		System.out.println(al);
		int sum=0;
		for (Integer i1 : al) {
			sum+=i1;
		}
		System.out.println("sum of elements:"+sum);
		int avg=sum/al.size();
		System.out.println("Avg of elements:"+avg);
		
//		Print sum of even numbers in list
		int evensum=0;
		for (Integer num : al) {
			if(num%2==0) {
				evensum+=num;
			}
		}
		System.out.println("sum of even numbers:"+evensum);
		
//		split List into two list
		
		List<Integer> l1=new ArrayList<>(Arrays.asList(4,9,8,5,0,10));
		List<Integer> left=new ArrayList<>();
		List<Integer> right=new ArrayList<>();
		for (int i=0;i<l1.size();i++) {
			if(i<(l1.size()/2)) {
				left.add(l1.get(i));
			}
			else {
				right.add(l1.get(i));
			}
		}
		System.out.println(left);
		System.out.println(right);
		
//		merging two list into single list
		left.addAll(right);
		System.out.println(left);
		
//		print duplicate value and frequency in {baby,ball,soap,baby,shampoo,chalk,soap,makeup,baby,lotion}
		List<String> l2=new ArrayList<>(Arrays.asList("baby","ball","soap","baby","shampoo","chalk","soap","makeup","baby","lotion"));

		List<String> dup = new ArrayList<>(l2);

		for (int i = 0; i < l2.size(); i++) {
			String word = l2.get(i);

			if (!dup.contains(word)) {
				int count = 0;

				for (int j = 0; j < l2.size(); j++) {
					if (word.equals(l2.get(j))) {
                count++;
					}
				}

				if (count > 1) {
					System.out.println(word + " → " + count);
					dup.add(word);
				}
			}
		}
		
//		print the highest repeated value in given list
		List<Integer> l3=new ArrayList<>(Arrays.asList(4,1,9,4,8,0,5,8,1,8,6));
		List<Integer> counted=new ArrayList<>();
		int maxcount=0;
		int maxvalue=0;
		for (Integer num : l3) {
			if(!counted.contains(num)) {
				int count=0;
				for (Integer duplicate : l3) {
					if(duplicate==num) {
						count++;
					}	
				}
				if(count>maxcount) {
					maxcount=count;
					maxvalue=num;
				}
			}
		}
		System.out.println(maxvalue+" is repeated->"+maxcount+"times");
		
//		remove repeated elements from list
		
		for (Integer num1 : l3) {
			if(!counted.contains(num1)) {
				int count=0;
				for (Integer rep : l3) {
					if(rep==num1) {
						count++;
					}
				}
				if(count>1) {counted.add(num1);}
			}
		}
		l3.removeAll(counted);
		System.out.println(l3);
		
//		print list of common elements from given two lists
		
		List<Integer> list1= new ArrayList<>(Arrays.asList(4,9,8,5));
		List<Integer> list2= new ArrayList<>(Arrays.asList(1,8,0,5,1,6));
		List<Integer> rep=new ArrayList<>();
		for (Integer f : list1) {
			for (Integer s : list2) {
				if(f==s) {
					rep.add(f);
				}
			}
		}
		System.out.println(rep);
	}

}
