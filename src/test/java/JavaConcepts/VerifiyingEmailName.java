package JavaConcepts;

public class VerifiyingEmailName {
	public static void main(String[] args) {
		
		String gmailName="abcd@gmail.com";
		String[] name= gmailName.split("@");
//		if(gmailName.endsWith("@gmail.com") &&
//				gmailName.length()<6 && 
//				gmailName.length()>30) {
//			System.out.println("Entered gmail Name is correct");
//		}
//		else {
//			System.out.println("Entered gmail Name is incorrect");
//		}
//		
		if(name.length==2) {
			if(!name[0].startsWith(".") && 
					!name[0].endsWith(".") && 
					!name[0].contains("..") && 
					name[0].matches("^[a-zA-Z0-9]+$")) {
				if(name[1].equalsIgnoreCase("gmail.com")) {
					System.out.println("valid Gmail");
				}
				else {
					System.out.println("gmail doesn't endswith @gmail.com");
				}
				
			}
			else {
				System.out.println("incorrect gmail");
			}
		}
		else {
			System.out.println("check the length of the gmail ");
		}
	}

}
