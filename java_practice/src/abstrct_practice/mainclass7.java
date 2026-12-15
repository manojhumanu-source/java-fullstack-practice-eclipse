package abstrct_practice;
abstract class ellipse{
	abstract void area();
}
class ellipse1 extends ellipse{
	void area() {
		double pi=3.142;
		double a=10;
		double b=20;
		double res=pi*a*b;
		System.out.println(res);
	}
}

public class mainclass7 {
public static void main(String[] args) {
	ellipse1 e1=new ellipse1();
	e1.area();
}
}
