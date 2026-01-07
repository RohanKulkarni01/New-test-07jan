//Write a java program to separate the Characters and digits from the string
public class SepaRatEcharacters {
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s1 = "rohan100s3s";
		char[] s2 = s1.toCharArray();// Convert string into toCharArray();
		
		StringBuffer names = new StringBuffer();
		StringBuffer digits  = new StringBuffer();
		
		for(char ch:s2) {
			
			if(Character.isDigit(ch)) {
				
				digits.append(ch);
			}
			else {
				
				names.append(ch);
			}
		}

		
		System.out.println("characters from the given strings are :"+ names);
		System.out.println("Digits from the given strings are: "+digits);
	}

}
