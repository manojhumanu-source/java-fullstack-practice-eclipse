package interfacee;
interface rectangle{
	void area();
}
class rectangle1 implements rectangle{
	public void area() {
		double w=12.23;
		double h=23.22;
		double res=w*h;
		System.out.println(res);
	}
}
public class main4 {
public static void main(String[] args) {
	rectangle1 r1= new rectangle1();
	r1.area();
}
}
