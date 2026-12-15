package exception_handling;

public class trycatchtrycatch {
	public static void main(String[] args) {
		try {
			int i=1/0;
		}
		catch(ArithmeticException e) {
			int[] arr= {10,20,30};
			try {
				System.out.println(arr[9]);
			}
			catch(ArrayIndexOutOfBoundsException e1){
				System.out.println("caught");
				
			}
		}
	}

}
