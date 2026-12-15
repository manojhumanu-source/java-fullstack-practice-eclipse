package collection_assignment_3_oct;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;

public class print_duplicate_words {
	public static void main(String[] args) {
		String s ="ab ab ei ee  ee ff fa ab";
		Map<String,Integer> m=new LinkedHashMap();
		for(String x:s.split(" ")) {
			m.put(x,m.getOrDefault(x,0)+1);
		}
		for(Entry<String,Integer> y:m.entrySet()) {
			if(y.getValue()>1) {
			System.out.println(y.getKey());
		}
	}}

}
