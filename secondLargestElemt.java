import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.Set;

public class secondLargestElemt {

	public static void main(String[] args) {

		int [] arr = {10,30,32,12,30,40,50,40,44,50,76};
//		
		Arrays.sort(arr);
		LinkedHashSet<Integer>arr1 = new LinkedHashSet<>();
		
		for(int num:arr) {
			
			arr1.add(num);		
		}
		for (int i=arr.length;i<arr.length-2;i--) {
			if(arr[i]>arr.length-2) {
			System.out.println(arr[i]);
			}
		}
		

	
//				Arrays.sort(arr);
//			
//			int secondLargElement = arr[arr.length-2];
//			System.out.println(secondLargElement);
			
//		LinkedList<Integer>Li = new LinkedList<Integer>();
//		for(int i = 0; i<8;i++) {
//		
//			Li.add(i);
//			
//		}
//			System.out.println(Li);
//			Li.remove(6);
//			System.out.println(Li);
		
//		HashSet<Integer>set1 = new HashSet<Integer>();
//		set1.add(10);
//		set1.add(12);
//		set1.add(10);// duplicate entry in map interface is not allowed 
//		set1.addAll(set1);
//		System.out.println(set1);
		
	}
}
