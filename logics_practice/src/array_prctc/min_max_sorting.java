package array_prctc;

import java.util.Arrays;

public class min_max_sorting {
	public static void main(String[] args) {
		int[] a= {3,6,1,5,4,2};
		Arrays.sort(a);
		System.out.println("1st min is"+" "+a[0]);
		System.out.println("2nd min is"+" "+a[1]);
		System.out.println("3rd min is"+" "+a[2]);
		System.out.println("1st max is"+" "+a[a.length-1]);
		System.out.println("2nd max is"+" "+a[a.length-2]);
		System.out.println("3rd max is"+" "+a[a.length-3]);
		
	}

}
