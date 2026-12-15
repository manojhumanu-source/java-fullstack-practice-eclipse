package array_prctc;
import java.util.Scanner;
public class dynamic_input {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("enter size");
	int n=sc.nextInt();
	int a[]=new int[n];
	System.out.println("enter values");
	for(int i=0;i<n;i++)
		a[i]=sc.nextInt();
	for(int i=0;i<n;i++) {
		System.out.print(a[i]+" ");
		sc.close();
	}
}
}
