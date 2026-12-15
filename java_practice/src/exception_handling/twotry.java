package exception_handling;

public class twotry { 
	public static void main(String[] args) {
		int[] arr= {1,2,3,4};
		int x=1/0;
		try{
			System.out.println(arr[9]);
		
		try{
			
			System.out.println(x);
		}
		catch(ArithmeticException e1) {
			System.out.println("caught");
		}
		}
		catch(ArrayIndexOutOfBoundsException a) {
			System.out.println("handled");
		}
		
	}
	}



