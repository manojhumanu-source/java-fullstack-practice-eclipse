package interfacee;
interface ellipse{
	void area();
}
class ellipse1 implements ellipse{
	public void area() {
		double pi=3.142;
		double a=10;
		double b=20;
		double res=pi*a*b;
		System.out.println(res);
	}
}
public class main7 {
public static void main(String[] args) {
	ellipse1 e1=new ellipse1();
	e1.area();
}
}
