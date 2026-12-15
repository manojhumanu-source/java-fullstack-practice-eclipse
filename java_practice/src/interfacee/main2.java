package interfacee;
interface triangle{
	void area();
}
class triangle1 implements triangle{
	public void area() {
		int b=12;
		int h=14;
		double res=0.5*b*h;
		System.out.println(res);
	}
}

public class main2 {
public static void main(String[] args) {
	triangle1 t1=new triangle1();
	t1.area();
}
}
