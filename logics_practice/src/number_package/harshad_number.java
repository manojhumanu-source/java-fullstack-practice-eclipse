package number_package;

public class harshad_number {
	public static void main(String[] args) {
		int no=18,no1=no,sum=0;
		while(no!=0) {
			int rem=no%10;
			sum+=rem;
		}
		no/=10;
		if(no1%sum==0) {
			System.out.println("harshad number");
		}
		else {
			System.out.println("not harshad number");
		}
	}

}
