package abstrct_practice;
abstract class trape
{
	abstract void area();
}
class trape1 extends trape{
	void area() {
		double a=22,b=11,h=33;
		double area=0.5*(a+b)*h;
		System.out.println(area);
	}
}

public class mainclass6 {
	public static void main(String[] args) {
		trape1 t1=new trape1();
		t1.area();
	}

}
