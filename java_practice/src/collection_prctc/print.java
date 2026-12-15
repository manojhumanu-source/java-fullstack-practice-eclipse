package collection_prctc;

public class print {
	public static void main(String[] args) {
		Object[] arr=new Object[10];
		arr[0]=10;
		arr[1]=20.32;
		arr[2]="hello";
		arr[3]='A';
		for(int i=0;i<arr.length;i++) {
			if(arr[i]!=null) {
				System.out.println(arr[i]);
			}
		}
	}

}
