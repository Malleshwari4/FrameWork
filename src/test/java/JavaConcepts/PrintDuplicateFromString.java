package JavaConcepts;

import java.util.LinkedHashMap;

public class PrintDuplicateFromString {

	public static void main(String[] args) {
		String s="java";
		
		//without Collections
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
				  if(count==2) {
					  System.out.println(str[i]+"-------->"+count);
					  
				  }
			  }
		 }
		 
		 //with Collections
		 
		 LinkedHashMap<Character, Integer> map= new LinkedHashMap<Character, Integer>();
		 for(int i=0;i<s.length();i++) {
			 char ch=s.charAt(i);
			 if(!map.containsKey(ch)) {
				 map.put(ch, 1);
			 }
			 else {
				 map.put(ch,map.get(ch)+1);
			 }
			 if(map.get(ch)==2) {
				  System.out.println(ch);
			 }
			
		 }
		 
		 //with inbuilt methods
		 
		 for(int i=0;i<s.length();i++ ) {
			 char ch= s.charAt(i);
			 if(s.indexOf(ch)!=s.lastIndexOf(ch) & s.indexOf(ch)==i) {
				 System.out.println(ch);
			 }
		 }
		 
	

	}

}
