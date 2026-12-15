package array_prctc;

public class tmin {
	public static void main(String[] args) {
		
	
	int[] a= {3,6,1,5,6,4,2};
	int fmin=a[0],smin=a[0],tmin=a[0];
	for(int i=0;i<a.length;i++) {
		if(a[i]<fmin) {
			tmin=smin;
			smin=fmin;
			fmin=a[i];
		}
		else if(a[i]<smin) {
			tmin=smin;
			smin=a[i];
		}
		else if(a[i]<tmin) {
			tmin=a[i];
		}
	}
	System.out.println(tmin);
	}
}
