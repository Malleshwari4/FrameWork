package JavaConcepts;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;

public class panagram {
	public static void main(String[] args) {
		
		String[] arr= { "earth","heart","care","race","dude"};
		
		   LinkedHashMap<String,ArrayList<String>> map = new LinkedHashMap<String, ArrayList<String>>();
		   for( int i=0;i<arr.length;i++) {
			   char[] sortt = arr[i].toCharArray();
			   Arrays.sort(sortt);
			   String value= new String(sortt);
			   if(!map.containsKey(value)) {
				   map.put(value, new ArrayList<String>());
				   map.get(value).add(arr[i]);
			   }
			   else {
				   map.get(value).add(arr[i]);
			   }
		   }
		   System.out.println(map.values());		
	}

}
