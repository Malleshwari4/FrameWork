package JavaConcepts;

public class ReversingaStringWithoutChangingSpaces {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s="Hii my name is madhu";
		String s1= s.replaceAll(" ","");
		 int index=s1.length()-1;
		for(int i=0;i<s.length();i++) {
			if(s.charAt(i)==' '){
				System.out.println(" ");
				
			}
			else {
				System.out.println(s1.charAt(index--));
			}
		}

	}

}
