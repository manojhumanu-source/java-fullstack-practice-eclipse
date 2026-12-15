package array_prctc;

public class max {//firstmax
	public static void main(String[] args) {
		
		int a[]= {1,2,4,8,4,2};
		int max=a[0];
		for(int i=0;i<a.length;i++) {
			if(a[i]>max) {
				max=a[i];
			}
		}
		System.out.println(max);
		
	}

}
