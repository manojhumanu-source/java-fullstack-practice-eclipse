package array_prctc;

public class prd_of_odd {
public static void main(String[] args) {
	int[] arr= {2,3,4,5,6,7};
	int prd=1;
	for(int i=0;i<arr.length-1;i++)
		if(arr[i]%2==0)
			prd*=arr[i];
	System.out.println(prd);
			
}
}
