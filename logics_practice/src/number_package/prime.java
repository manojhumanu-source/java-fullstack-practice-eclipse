package number_package;

public class prime {
	public static void main(String[] args) {
		int no=9;
		boolean flag=true;
		if(no<=1) {
			flag=false;
		}else {
			for(int i=2;i<=no/2;i++) {
				if(no%i==0) {
					flag=false;
					break;
				}
			}
		}
		
		if(flag) {
			System.out.println("prime");
		}
		else {
			System.out.println("not a prime");
		}
	}
	

}
