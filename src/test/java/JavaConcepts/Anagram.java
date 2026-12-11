package JavaConcepts;

import java.util.Arrays;

public class Anagram {
	
	public static void main(String[] args) {
		
		String s1= "listen";
		String s2="silent";
		if(s1.length()==s2.length()) {
			char[] arr1= s1.toCharArray();
			char[] arr2= s2.toCharArray();
			Arrays.sort(arr1);
			Arrays.sort(arr2);
			 boolean result = Arrays.equals(arr1,arr2);
			 if(result) {
				 System.out.println("anagram");
			 }
			 else {
				 System.out.println("not anagram");
			 }
			
		}
		else {
			System.out.println("init anagram");
		}
		
		
	}
	

}
