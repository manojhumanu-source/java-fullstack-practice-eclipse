package interfacee;
interface square{
	void area();
}
class square1 implements square{
	public void area() {
		int s=13;
		int res=s*s;
		System.out.println(res);
	}
}

public class main3 {
public static void main(String[] args) {
	square1 s1= new square1();
	s1.area();
}
}
