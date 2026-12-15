package collection_prctc;

import java.util.Arrays;

public class array_copy_2 {
	public static void main(String[] args) {

		Object[] a= {10,20,30,40,50};
		Object[] b= {'A','B','C','d','e',null,null,null,null,null};
		
		System.arraycopy(a,0,b,5,a.length);
	
	
		System.out.println(Arrays.toString(b));
		
	
	}

}
