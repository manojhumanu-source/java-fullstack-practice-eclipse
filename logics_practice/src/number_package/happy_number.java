package number_package;

public class happy_number {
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
		int no=19;
		while(no>9) {
			no=summ(no);
		}
		if(no==1||no==7)
		System.out.println(no+" is happy number");
		else
			System.out.println("not happy number");
	}
}
