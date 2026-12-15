package logics_4_oct;

public class _1st_positive_number_in_arr {
public static void main(String[] args) {
	int[] a= {1,2,3,4,5,6,7,9};
	int n=a[a.length-1],sum=0;
	int res=n*(n+1)/2;
	for(int x:a) {
		sum+=x;
	}
	System.out.println(res-sum);
}
}
