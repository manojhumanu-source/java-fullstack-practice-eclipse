package abstrct_practice;
abstract class triangle{
	abstract void area();
}
class triangle1 extends triangle{
	void area() {
		int b=12;
		int h=14;
		double res=0.5*b*h;
		System.out.println(res);
	}
}
public class mainclass2 
{
	public static void main(String[] args) {
		triangle1 t1 = new triangle1();
		t1.area();
	}

}
