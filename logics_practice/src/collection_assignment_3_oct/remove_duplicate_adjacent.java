package collection_assignment_3_oct;

import java.util.LinkedHashMap;
import java.util.Map;

public class remove_duplicate_adjacent {
	public static void main(String[] args) {
		String s="aabbccddeeaa";
		Map<Character,Integer> m=new LinkedHashMap<>();
		for(char x:s.toCharArray()) {
			m.put(x, m.getOrDefault(x, 0)+1);
		}
		for(Map.Entry<Character, Integer> y:m.entrySet()) {
//			f 
				System.out.print(y.getKey());
			}
		}
	}


