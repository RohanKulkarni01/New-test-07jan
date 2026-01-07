import java.util.Arrays;

public class AnagramProgram {
	
	public static void main(String[] args) {
		String s1 = "GOD";
		String s2 = "do0";
		
		char ch1[] = s1.toLowerCase().toCharArray();
		char ch2[] = s2.toLowerCase().toCharArray();
		
		Arrays.sort(ch1);
		Arrays.sort(ch2);
		
		if(ch1.length!=ch2.length) {
			
			System.out.println("Strings are not anagram");
		
		}
		
		else {
			
			if(Arrays.equals(ch1, ch2))
			{
				System.out.println("Given Strings are Anagrams");
				
				
			}
			else {
			
				
			System.out.println("Strings are not anagram");
			}	
		}
				
			}
	
}
