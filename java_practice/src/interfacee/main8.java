package interfacee;
interface sector{
	void area();
}
class sector1 implements sector{
	public void area() {
		double r=10;
		double theta=23;
		double res=0.5*r*r*theta;
		System.out.println(res);
	}
}
public class main8 {
public static void main(String[] args) {
	sector1 s1=new sector1();
	s1.area();
}
}
