package JavaConcepts;

public class RemoveTheConsicutiveCharcters {

	public static void main(String[] args) {
//		String str="abccba";
//		System.out.println(str);
//		String res="";
//		for ( int i=0;i<str.length()-1;i++) {
////			  res= res+str.charAt(i);
//			if(str.charAt(i)==str.charAt(i+1)) {
//				str=str.substring(0,i)+str.substring(i+2);
//				i=0;
//				System.out.println(str);
//			}
////			res="";
//	}
		
		String str="abccba";
		System.out.println(str);
		String res="";
		for ( int i=0;i<str.length()-1;i++) {
//			  res= res+str.charAt(i);
			if(str.charAt(i)==str.charAt(i+1) & str.charAt(i)==str.charAt(i+2)) {
				str=str.substring(0,i)+str.substring(i+3);
				i=-1;
				System.out.println(str);
			}
//			res="";
	}
//		String str="abccba";
//		System.out.println(str);
//		String res="";
//		for ( int i=0;i<str.length()-1;i++) {
//			  res= res+str.charAt(i);
//			if(str.charAt(i)==str.charAt(i+1)) {
//				str=str.substring(0,i)+str.substring(i+2);
//				i=-1;
//				System.out.println(str);
//			}
//			res="";
//		}
//		
		

	}

}
