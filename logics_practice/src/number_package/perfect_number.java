package number_package;

public class perfect_number {
	public static void main(String[] args) {//6,28,496,8128
		int no=6;
		int sum=0;
		for(int i=1;i<=no/2;i++) {
			if(no%i==0) {
				sum=sum+i;
			}
		}
		if(sum==no) {
			System.out.println("perfect number");
		}
		else {
			System.out.println("not perfect number");
		}
	}

}
