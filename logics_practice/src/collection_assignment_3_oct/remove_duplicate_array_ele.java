package collection_assignment_3_oct;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;

public class remove_duplicate_array_ele {
	public static void main(String[] args) {
		int[] a= {1,2,3,2,1,3,4,56,7,8};
		Map<Integer,Integer> m=new LinkedHashMap();
		for(int x:a) {
			m.put(x,m.getOrDefault(x,0)+1);
		}
		for(Entry<Integer,Integer> y:m.entrySet()) {
			if(y.getValue()==1) {
			System.out.println(y.getKey());
		}
	}}
}
