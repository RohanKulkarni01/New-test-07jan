import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

public class SortStringAlphabatically {

	public static void main(String[] args) {
		String str ="My Name is Rohan";
		String str2 = str.replace(" ","").toLowerCase();
		char[] ch2=str2.toCharArray();
		Arrays.sort(ch2);
		String SortedStr = new String(ch2);
		System.out.println("Sorted String is "+SortedStr);
		
		
		
	}

}
