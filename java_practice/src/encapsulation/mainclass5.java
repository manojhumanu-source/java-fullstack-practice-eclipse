package encapsulation;
class googlepay{
	private int upipin=232345;
	public int getpwd(){
		return upipin;
	}
	public void setpwd(int upipin) {
		this.upipin=upipin;
		
	}
}
public class mainclass5 {
	public static void main(String[] args) {
		googlepay i1=new googlepay();
		
		System.out.println(i1.getpwd());
		i1.setpwd(122989);
		System.out.println(i1.getpwd());
	}

}
