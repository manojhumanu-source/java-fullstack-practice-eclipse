package array_prctc;

import java.util.Arrays;

public class arrays_cls_prctc {
	public static void main(String[] args) {
		int[] a= {1,2,3,4,5};
		//normal for loop
		for(int i=0;i<a.length;i++)
			System.out.print(a[i]+" ");
		//for each loop
		for(int x:a) {
			System.out.println( x+" ");
		}
		//arrays class and tostringmethod
		System.out.println(Arrays.toString(a));
	}

}
