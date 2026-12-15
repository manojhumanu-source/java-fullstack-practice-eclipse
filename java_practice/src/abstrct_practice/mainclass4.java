package abstrct_practice;
abstract class rectangle
{
	abstract void area();
}
class rectangle1 extends rectangle
{
	void area() {
		double w=10.23;
		double h=23.22;
		double res=w*h;
		System.out.println(res);
	}
}

public class mainclass4 {
	public static void main(String[] args) {
		rectangle1 r1= new rectangle1();
		r1.area();
	}

}
