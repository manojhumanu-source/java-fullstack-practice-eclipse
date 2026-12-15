package number_package;

public class spy_number {
public static void main(String[] args) {//22,123.132,1124
	int no=22;
	int sum=0,prd=1;
	while(no!=0) {
		int rem=no%10;
		sum+=rem;
		prd*=rem;
		no/=10;
	}
	if(sum==prd) {
		System.out.println("spy number");
	}
	else {
		System.out.println("not a spy number");
	}
}
}
