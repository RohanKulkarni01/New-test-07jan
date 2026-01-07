import java.util.Arrays;

public class MaxMinElement {

	public static void main(String[] args) {
	
		int [] arr = {10,20,30,22,40,44,31,28,29,94,3,2,2,0};
		
		Arrays.sort(arr);
		int max= arr[ arr.length-1];
		int min =arr[0];
		
		
		System.out.println("Min Element in Array :"+ min);
		
		System.out.println("Max Element in Array : "+ max );
	}

}
