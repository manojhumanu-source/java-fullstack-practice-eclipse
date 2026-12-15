package collection_assignment_3_oct;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;

public class remove_duplicate_numbers {
public static void main(String[] args) {
		
		
		int num=224533;
		Map<Integer,Integer> m=new LinkedHashMap();
		
		while(num!=0) {
			int rem=num%10;
			
			
			m.put(rem,1);
			
			num/=10;
		}
		
		System.out.println(m.keySet());
		}
	}

