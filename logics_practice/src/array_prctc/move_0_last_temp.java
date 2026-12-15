package array_prctc;

import java.util.Arrays;

public class move_0_last_temp {
public static void main(String[] args) {
	int[] a= {1,0,3,0,3,56,5,0};
	int[] t=new int[a.length];
	int j=0;
	for(int i=0;i<a.length;i++) {
		if(a[i]!=0) {
			t[j++]=a[i];
		}
	}
	System.out.println(Arrays.toString(t));
}
}
