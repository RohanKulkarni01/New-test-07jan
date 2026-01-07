
public class PairOfSum {

	public static void main(String[] args) {
		
		int [] arr = {0,1,2,7,4,3,8,5,9,10,14,15};
		int sum = 15;
	
		
		for (int i=0;i<arr.length;i++) {
			
			for (int j=i+1;j<arr.length;j++) {
				
				if(arr[i]+arr[j]== sum) {
				
					System.out.println("[" + arr[i]+ "," +arr[j]+"]");
				}
				
			}
						
		}

	}

}
