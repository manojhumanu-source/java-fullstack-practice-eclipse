package fibonacci;

public class fib2 {
	public static void main(String[] args) {
		int f1=0,f2=1,f3=0;
		int range=10,i=2;
		System.out.println(f1);
		System.out.println(f2);
	    while(i<range) {
	    	f3=f1+f2;
	    	System.out.println(f3);
	    	f1=f2;
	    	f2=f3;
	    	i++;
	    }}}
