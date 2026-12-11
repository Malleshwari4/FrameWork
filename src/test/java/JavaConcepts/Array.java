package JavaConcepts;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;

public class Array {
	public static void main(String[] args) {

//		String [] str= { "java@12","SQL@","malayalam@","Apple"};
//		//olp:[Apple,java,malayalam,sql]
//		
//		for(int i=0;i<str.length;i++)
//		{
//			str[i]=str[i].replaceAll("[^a-zA-Z]","");
//			
//		}
//		Arrays.sort(str);	
//		System.out.println(Arrays.toString(str));
//	}

		// find the num how many number are reapeating 3 times in array

//	int[] arr = {1,1,1,1,2,2,2,3,3,4,4,4};
//	int tcount=0;
//	
//	for( int i=0;i<arr.length;){
//		 int count=1;
//		 int j=i+1;
//		while(j<arr.length && arr[i]==arr[j]) {
//			count++;
//			j++;
//		}
//		if(count==3) {
//			tcount ++;
//		}
//		i=j;
//	}
//	System.out.println(tcount);

		// print the index of duplicate numbers

		int[] arr = { 1, 2, 3, 4, 1, 2, 1, 4, 5, 6, 3, 2, 1 };

		LinkedHashMap<Integer, ArrayList<Integer>> map = new LinkedHashMap<>();

//		for (int i = 0; i < arr.length; i++) {
//			boolean flag=false;
//			for (int j = i+1; j < arr.length; j++) {
//				if (arr[i] == arr[j] && flag==false) {
//					
//					if (!map.containsKey(arr[i])) {
//						map.put(arr[i], new ArrayList<Integer>());
//					}
//					flag=true;
//					map.get(arr[i]).add(j);
//
//				}
//			}
//
//		}
//		System.out.println(map);

		for (int i = 0; i < arr.length; i++) {

			if (!map.containsKey(arr[i])) {
				map.put(arr[i], new ArrayList<Integer>());
			} else {
				map.get(arr[i]).add(i);
			}

		}
		map.values().removeIf(ArrayList<Integer>::isEmpty);

		System.out.println(map);

	}

}
