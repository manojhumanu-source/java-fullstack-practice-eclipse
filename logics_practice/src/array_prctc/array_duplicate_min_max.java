package array_prctc;

public class array_duplicate_min_max {
	public static void main(String[] args) {
		int[] a= {2,7,6,7,3,1,5};
		int fmax=a[0],smax=a[0],tmax=a[0];
		for(int x:a) {
			if(x>fmax) {
				tmax=smax;
				smax=fmax;
				fmax=x;
			}
			else if(x>smax&&x!=fmax) {
				tmax=smax;
				smax=x;
			}
			else if(x>tmax&&x!=fmax) {
				tmax=x;
			}
		}
		System.out.println(tmax);
		System.out.println(smax);
		System.out.println(fmax);
	}

}
