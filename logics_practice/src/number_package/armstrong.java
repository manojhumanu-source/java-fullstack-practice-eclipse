package number_package;

public class armstrong {
public static void main(String[] args) {
	int no=153,count=0,temp=no,sum=0,copy=no;
	while(no!=0) {
		count++;
	}
	while(temp!=0) {
		int rem=no%10;
		sum+=Math.pow(rem, count);
		temp/=10;
	}
	if(copy==sum) {
		System.out.println("armstrong number");
	}
	else {
		System.out.println("not armstrong number");
	}
}
}
