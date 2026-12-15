package abstrct_pr;
abstract class juice_shop{
	abstract void apple();
	abstract void mango();
}
class jar extends juice_shop
{
	void apple(){
		System.out.println("apple juice");
	}
	void mango() {
		System.out.println("mango juice");
	}
	
}

public class mainclass {
	public static void main(String[] args) {
		
	
	jar j1=new jar();
	j1.apple();
	j1.mango();
	}
}
