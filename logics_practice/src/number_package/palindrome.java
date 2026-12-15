package number_package;

public class palindrome {
	public static void main(String[] args) {
		int no=12321,copy=no;
		int res=0;
		while(no!=0) {
			int rem=no%10;
			res=(res*10)+rem;
			no/=10;
		}
		if(copy==res)
		System.out.println("palindreme");
		else {
			System.out.println("not palindrome");
		}
			
	}
}
