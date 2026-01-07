import java.util.HashMap;
import java.util.Map;

public class OccurenceOfCharacters {

	public static void main(String[] args) {
	
		String Str = "Testt";
		String s2 = Str.toLowerCase();
			Map<Character,Integer>map = new HashMap();
			
			char[] chars=s2.toCharArray();
		
			for (char ch :chars) {
				if(!map.containsKey(ch)) {// It will check if character ch is present in map
									     //If not present then it will store the key alongwith it's count
					map.put(ch, 1);	
				}
				else {
					
				int value =	map.get(ch);
					map.put(ch, value +1);	
				}
				
			}
				System.out.println(map);
		}

	}
	

