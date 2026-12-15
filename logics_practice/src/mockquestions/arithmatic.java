package mockquestions;
import java.util.Scanner;
class arithmatic{
	static void add(int a, int b) {
		int res=a+b;
		System.out.println(res);
		
	}
	static void sub(int a,int b) {
		int res=a-b;
		System.out.println(res);
	}
	static void mul(int a,int b) {
		double res=a*b;
		System.out.println(res);
	}
	static void div(int a,int b) {
		double res=a/b;
		System.out.println(res);
	}


public static void main(String[] args) {
	
	Scanner sc = new Scanner(System.in);
	System.out.println("enter a");
	int a=sc.nextInt();
	System.out.println("enter b");
	int b=sc.nextInt();
	System.out.println("enter num");;
	int num=sc.nextInt();
	sc.close();
	switch(num) {
	case 1:{
		add(a,b);
		break;
	}
	case 2:{
		sub(a,b);
		break;
	}
	case 3:{
		mul(a,b);
		break;
	}
	case 4:{
		div(a,b);
		break;
	}
	default :{
		System.out.println("enter valid input");
	}
	}
	}

}

