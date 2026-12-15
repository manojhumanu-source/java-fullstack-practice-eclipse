package array_prctc;

public class tmax {
		public static void main(String[] args) {
			
			int a[]= {3,1,6,5,4,2};
			int fmax=a[0];
			int smax=a[0];
			int tmax=a[0];
			for(int i=0;i<a.length;i++) {
				if(a[i]>fmax) {
					tmax=smax;
					smax=fmax;
					fmax=a[i];
				}
				else if(a[i]>smax) {
					tmax=smax;
					smax=a[i];
				}
				else if(a[i]>tmax) {
					tmax=a[i];
				}
			}
			System.out.println(tmax);
			
		}

	}





