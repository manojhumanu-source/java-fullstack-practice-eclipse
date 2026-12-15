package number_package;

public class prodeven {
	public static void main(String[] args) {
		int no=1234;
		int sum=1;
		while(no!=0) {
			int rem=no%10;
			sum=sum*rem;
			no=no/10;
			
		}
		System.out.println(sum);
	}
}
