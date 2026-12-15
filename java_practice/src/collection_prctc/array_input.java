package collection_prctc;

public class array_input {
	static Object[] arr= {1,2,3,5,7,8};
	static void add(int input) {
		int a=input;
		int b=input;
		int c=a+b;
		System.out.println(c);
	}
	public static void main(String[] args) {
		for(int i=0;i<arr.length;i++) {
			if(arr[i]!=null) {
				System.out.println((int)( arr[i]));
			}
		}
	}

}
