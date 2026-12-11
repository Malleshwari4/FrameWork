package JavaConcepts;

public class largestPalandrom {

	public static void main(String[] args) {
		
		String str[]= {"mom","madam","malayalam","java"};
		String longest="";
		
		for ( int i=0;i<str.length;i++) {
			String word=str[i];
			  String rev="";
			  for ( int j=0;j<word.length();i++) {
				  rev=word.charAt(j)+rev;
			  }
			  if(word.equals(rev)) {
				  if(word.length()>longest.length()) {
					  longest=word;
				  }
			  }
		}
		System.out.println(longest);
		
	}

}
