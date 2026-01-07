import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Set;

public class RemoveDuplicates {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int [] arr = {10,30,32,40,12,40,44,50,76,30};
		Set<Integer> set = new LinkedHashSet<>();// Sorts and removes the duplicates
		for(int num:arr) {
			set.add(num);	
		}
		int [] uniqueArray = set.stream().mapToInt(Integer::intValue).toArray();
		
		Arrays.sort(uniqueArray);
		System.out.println(Arrays.toString(uniqueArray));
	
	}

}
