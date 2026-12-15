package array_prctc;

public class fmin {
	public static void main(String[] args) {
		int[] arr= {2,4,1,5,33,11};
		int fmin=arr[0];
		for(int i=0;i<arr.length;i++) {
			if(arr[i]<fmin) {
				fmin=arr[i];
				
			}
		}
		System.out.println(fmin);
	}

}
