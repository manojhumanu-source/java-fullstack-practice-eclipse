package number_package;

public class factor_return {
public static int factor(int no) {
	int fact=1;
	for(int i=no;i>=1;i--) {
		fact=fact*i;
	}
	return(fact);
}
public static void main(String[] args) {
	int no=8;
	System.out.println(factor(no));
}
}
