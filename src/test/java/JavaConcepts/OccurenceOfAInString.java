package JavaConcepts;

import java.util.LinkedHashMap;

public class OccurenceOfAInString {
	public static void main(String[] args) {
		String s="java";
		 char[] str=s.toCharArray();
		 for(int i=0;i<s.length();i++) {
			  int count=1;
			  for( int j=i+1;j<s.length();j++) {
				  if(str[j]==str[i]) {
					  count++;
					  str[j]='\0';
				  }
			  }
			  if(str[i]!='\0') {
			  System.out.println(str[i]+"-------------->"+count);
			  }
		 }
		 
		 LinkedHashMap<Character, Integer> map= new LinkedHashMap<Character, Integer>();
		 for(int i=0;i<s.length();i++) {
			 char ch=s.charAt(i);
			 if(!map.containsKey(ch)) {
				 map.put(ch, 1);
			 }
			 else {
				 map.put(ch,map.get(ch)+1);
			 }
			
		 }
		 System.out.println(map);
		
	}

}
