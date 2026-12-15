package abstrct_practice;
abstract class sector
{
	abstract void area();
}
class sector1 extends sector{
	void area() {
		double r=10;
		double theta=20;
		double res =0.5*r*r*theta;
		System.out.println(res);
	}
}
public class mainclass8 {
	public static void main(String[] args) {
		sector1 s1=new sector1();
		s1.area();
	}

}
