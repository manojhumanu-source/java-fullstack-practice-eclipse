package array_prctc;

import java.util.Arrays;

public class array_without_arraycopy {
	public static void main(String[] args) {
		int[] a1= {12,34,34};
		int[] a2= {23,33,13};
		int[] temp=new int[a1.length+a2.length];
		int j=0;
		for(int i=0;i<a1.length;i++)
			temp[j++]=a1[i];
		
		for(int i=0;i<a2.length;i++)
			temp[j++]=a2[i];
		Arrays.sort(temp);
		System.out.println(Arrays.toString(temp));
		
	}

}
