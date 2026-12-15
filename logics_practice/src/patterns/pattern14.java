package patterns;

public class pattern14 {
public static void main(String[] args) {
	int no=1;
	for(int row=1;row<=5;row++) {
		for(int col=1;col<=5;col++) {
			if(col<=row) {
				System.out.print(no+" ");
			no=no+2;
			}
			else {
				System.out.print(" ");
			}
		}
		System.out.println("");
	}
}
}
