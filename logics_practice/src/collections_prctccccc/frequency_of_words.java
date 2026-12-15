package collections_prctccccc;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;

public class frequency_of_words {
public static void main(String[] args) {
	String s="hi heeelo hi hello hello bye";
	Map<String,Integer> m=new LinkedHashMap<String, Integer>();
	for(String x:s.split(" ")) {
		m.put(x, m.getOrDefault(x, 0)+1);
		
		for(Entry<String,Integer> y:m.entrySet()) {
			System.out.println(y.getKey()+" "+y.getValue());
		}
		
	}
}
}
