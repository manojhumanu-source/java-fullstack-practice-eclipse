package collection_assignment_3_oct;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;

public class print_dupliacte_numbers {
	public static void main(String[] args) {
		
		
		int num=1234514432;
		Map<Integer,Integer> m=new LinkedHashMap();
		while(num!=0) {
			int rem=num%10;
			m.put(rem,m.getOrDefault(rem, 0)+1);
			num/=10;
		}
		for(Entry<Integer,Integer> y:m.entrySet())
		{
			if(y.getValue()>1) {
			System.out.println(y.getKey()+ " "+ y.getValue());
		}
		}
	}
}
