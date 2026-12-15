package number_package;

public class sum_square_each {
	public static void main(String[] args) {
		int no=1234;
	    int sum=0;
	    while(no!=0) {
	    	int rem=no%10;
	    	sum+=rem*rem;
	    	no/=10;
	    }
	    System.out.println(sum);
	}

}
