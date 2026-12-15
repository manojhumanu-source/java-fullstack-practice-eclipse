package logics_4_oct;

public class intersection_of_array {
public static void main(String[] args) {
	int[] a1= {1,2,3,4,5},a2= {3,4,5};
	for(int i=0;i<a1.length;i++) {
		for(int j=0;j<a2.length;j++) {
			if(a1[i]==a2[j]) {
				System.out.println(a1[i]);
			}
		}
	}
}
}
