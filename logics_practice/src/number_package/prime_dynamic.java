package number_package;

import java.util.Scanner;

public class prime_dynamic {
static boolean isprime(int no) {
	if(no<=1) {
		return false;
	}else {
		for(int i=2;i<=Math.sqrt(no);i++) {
			if(no%i==0) {
				return false;
			}
		}
	}
	return true;
}
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("enter the num: ");
	if(isprime(sc.nextInt())) {
		System.out.println("is a prime num");
	}else {
		System.out.println("is not a prime");
	}
	sc.close();
}

}
