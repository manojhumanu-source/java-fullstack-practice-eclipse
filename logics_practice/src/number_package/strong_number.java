package number_package;

public class strong_number {
	public static int factor(int no) {
		int fact=1;
		for(int i=no;i>=1;i--) {
			fact=fact*i;
		}
		return(fact);
	}
	public static void main(String[] args) {
		int no=145,copy=no,sum=0;
		while(no!=0) {
			int rem=no%10;
			sum+=factor(rem);
			no/=10;
		}
		if(copy==sum) {
			System.out.println("strong number");
		}
		else {
			System.out.println("not strong number");
		}
	}
}
