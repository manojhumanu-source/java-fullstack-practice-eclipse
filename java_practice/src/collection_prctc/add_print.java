package collection_prctc;

public class add_print {
	static Object[] arr=new Object[10];
	public static void main(String[] args) {
		
			add();
			printing();
		
	}
	static void add() {
		arr[0]=10;
		arr[1]=20.34;
		arr[2]='A';
		arr[3]="hello";
	}
	static void printing() {
		for(int i=0;i<arr.length;i++) {
			if(arr[i]!=null) {
				System.out.println(arr[i]);
			}
		}
	}

}
