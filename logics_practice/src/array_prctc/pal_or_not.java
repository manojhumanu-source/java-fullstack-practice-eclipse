package array_prctc;

public class pal_or_not {
public static void main(String[] args) {
	int[] a= {1,2,2,1};
	int i=0,j=a.length-1;
	while(i<j) {
		if(a[i]!=a[j]){
			System.out.println("not a palindrome");
			return;
			}
			i++;j--;
		}
	System.out.println(" a palindrome");
}}

