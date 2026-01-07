
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
public class ReverseArrayList {


	    public static void main(String[] args) {
	        int[] arr = {1,2,3,4,5,6,7,8,9,10,11,12,13,14,15};

	        for (int i = 0; i < arr.length; i++) {
	            if (arr[i] % 3 == 0 && arr[i] % 5 == 0) {
	                System.out.println("FizzBuzz");
	            } else if (arr[i] % 3 == 0) {
	                System.out.println("Fizz");
	            } else if (arr[i] % 5 == 0) {
	                System.out.println("Buzz");
	            } else {
	                System.out.println(arr[i]);
	            }
	        }
	    }
	}

//		ArrayList<Integer>arr = new ArrayList<>();
//		
//		arr.add(1);
//		arr.add(20);
//		arr.add(3);
//		arr.add(2);
//		
//		Collections.reverse(arr);
//		System.out.println(arr);
//	}


