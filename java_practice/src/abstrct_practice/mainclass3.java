package abstrct_practice;
abstract class square{
	abstract void area();	
}
class square1 extends square{
	void area() {
		int a=10;
		int res=a*a;
		System.out.println(res);
	}
}

public class mainclass3 {
	public static void main(String[] args) {
		square1 s1=new square1();
		s1.area();
	}

}
