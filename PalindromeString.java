
public class PalindromeString {

	public static void main(String[] args) {
	
		String s1 = "1213";
		String reveresed = "";
	
		for (int i= s1.length()-1;i>=0;i--) {
			reveresed = reveresed+s1.charAt(i);	
		}
			if(s1.equalsIgnoreCase(reveresed)) {
				
				System.out.println(s1+ " is Palindorme");
			}
			else {
				
				System.out.println(s1 +" is not a palindrome");
			}
		}
	}

