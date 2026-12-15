package array_prctc;

import java.util.Arrays;

public class array_copy_3values {


 
public static void main(String[] args) {
	int[] a= {1,2,3};
	int[] b= {4,5,6};
	int[] c= {7,9,8};
	int[] temp=new int[a.length+b.length+c.length];
	System.arraycopy(a,0,temp,0,a.length);
	System.arraycopy(b, 0, temp, a.length, b.length);
	System.arraycopy(c, 0, temp, a.length + b.length,c.length);
	Arrays.sort(temp);
	System.out.println(Arrays.toString(temp));
	
}
}



