package interfacee;
interface circle{
	void area();
}
 class circle1 implements circle{
	public void area() {
		double pi=3.142;
		double r=5.0;
		double res=pi*r*r;
		System.out.println(res);
	}
}
public class main1 {
	public static void main(String[] args) {
		circle1 c1=new circle1();
		c1.area();
	}

}
