package interfacee;
interface trape{
	void area();
}
class trape1 implements trape{
	public void area() {
		double a=22,b=33,h=33;
		double res=0.5*(a+b)*h;
		System.out.println(res);
	}
}
public class main6 {
public static void main(String[] args) {
	trape1 t1=new trape1();
	t1.area();
}
}
