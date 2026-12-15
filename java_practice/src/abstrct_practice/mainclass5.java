package abstrct_practice;

abstract class para
{
	abstract void area();
}
class para1 extends para{
	void area() {
		int b=20;
		int h=22;
		int area1=b*h;
		System.out.println(area1);
		
	}
}

public class mainclass5 {
	public static void main(String[] args) {
		para1 p1=new para1();
		p1.area();
	}

}
