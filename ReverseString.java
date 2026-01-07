import java.util.Arrays;

public class ReverseString {
	public static void main(String[] args) {

		String str = "My name is ROhan and this is test";
		String str2 = str.replaceAll(" ", "");
		
		for(int i=str2.length()-1;i>=0;i--) {
			
			System.out.print(str2.charAt(i));
		}
				
	}
		
		
	}


