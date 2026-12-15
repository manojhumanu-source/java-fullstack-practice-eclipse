package search;

public class linearsearch {
	public static void main(String[] args) {
		int[] a= {1,2,3,4,5,6};
		int search=4;
		
		for(int i=0;i<a.length;i++) {
			if(a[i]==search) {
				System.out.println("the value found at index"+i);
				return;
			}
		}
		System.out.println("the element not found");
	}

}
