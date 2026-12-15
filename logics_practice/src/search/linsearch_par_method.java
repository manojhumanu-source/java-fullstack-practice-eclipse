package search;

public class linsearch_par_method {
	static int linsearch(int[] a,int search) {
		for(int i=0;i<a.length;i++) {
			if(a[i]==search) {
				return i;
				
			}
		}
		return -1;
	}
	public static void main(String[] args) {
		int a[]= {1,2,3,4,5,6};
		
		System.out.println(linsearch(a,5));
	}
	}
   


