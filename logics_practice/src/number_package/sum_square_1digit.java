package number_package;

public class sum_square_1digit {
public static int summ(int no) {
		
		int sum=0;
		while(no!=0) {
			int rem=no%10;
			sum+=rem*rem;
			no=no/10;
			
		}
		return  sum;
	}
	public static void main(String[] args) {
		int no=1234;
		while(no>9) {
			no=summ(no);
		}
		System.out.println(no);
	}

}
