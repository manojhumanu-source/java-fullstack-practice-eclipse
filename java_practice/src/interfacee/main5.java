package interfacee;
interface para{
	void area();
}
class para1 implements para{
	public void area() {
		int b=20;
		int h=22;
		int res=b*h;
		System.out.println(res);
	}
}

public class main5 {
public static void main(String[] args) {
	para1 p1=new para1();
	p1.area();
}
}
