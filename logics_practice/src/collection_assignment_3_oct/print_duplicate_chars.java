package collection_assignment_3_oct;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
public class print_duplicate_chars {
		public static void main(String[] args) {
			String s ="abcdeeefffaaa";
			Map<Character,Integer> m=new LinkedHashMap();
			for(char x:s.toCharArray()) {
				m.put(x,m.getOrDefault(x,0)+1);
			}
			for(Entry<Character,Integer> y:m.entrySet()) {
				if(y.getValue()>1) {
				System.out.println(y.getKey()+" "+y.getValue());
			}
		}}

	}



