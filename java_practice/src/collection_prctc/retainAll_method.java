package collection_prctc;

public class retainAll_method {
static Object[] arr= {10,15,20,25,30};
static Object[] abb= {10,20,30,40};

static boolean Conatains(Object obj) {
	for(int i=0;i<abb.length;i++) {
		if(abb[i]!=null&&abb[i].equals(obj)) {
			return true;
		}
	}
	return false;
}
static void retainAll(Object[] arr) {
	for(int i=0;i<arr.length;i++) {
		if(!Conatains(arr[i]))
			arr[i]=null;
	}
}
public static void main(String[] args) {
	System.out.println("b444444");
	for(int i=0;i<arr.length;i++) {
		System.out.println(arr[i]);
	}
	for(int i=0;i<abb.length;i++) {
		System.out.println(abb[i]);
	}
	retainAll(arr);
	System.out.println("A444444");
	for(int i=0;i<arr.length;i++) {
		System.out.println(arr[i]);
	}
	for(int i=0;i<abb.length;i++) {
		System.out.println(abb[i]);
	}
}
}



