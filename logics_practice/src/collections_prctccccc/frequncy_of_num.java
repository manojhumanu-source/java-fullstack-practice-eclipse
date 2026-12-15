package collections_prctccccc;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;

public class frequncy_of_num {
	public static void main(String[] args) {
		int num=123454432;
		Map<Integer,Integer> m=new LinkedHashMap();
		while(num!=0) {
			int rem=num%10;
			m.put(rem,m.getOrDefault(rem, 0)+1);
			num/=10;
		}
		for(Entry<Integer,Integer> y:m.entrySet()) {
			System.out.println(y.getKey()+ " "+ y.getValue());
		}
		
	}

}
