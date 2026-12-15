package number_package;

public class assignment2 {
	public static boolean isprime(int no) {
		boolean f =true;
		if(no<=1) {
			f=false;
			return f;
			}
		
		else {
			for(int i=2;i<=no/2;i++) {
				if(no%i==0)
					f=false;
				return f;
			}
		}
		return f;
		}
	public static void main(String[] args) {
		int[] a= {1,2,3,4,5,7,8,11};
		for(int i=0;i<a.length;i++) {
			if(!isprime(a[i]))
			System.out.println(a[i]);
		}
	}
	

}
