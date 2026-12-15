package encapsulation;
class paytm{
	private int upipin=232345;
	public int getpwd(){
		return upipin;
	}
	public void setpwd(int upipin) {
		this.upipin=upipin;
		
	}
}
public class mainclass4 {
	public static void main(String[] args) {
		paytm i1=new paytm();
		
		System.out.println(i1.getpwd());
		i1.setpwd(908989);
		System.out.println(i1.getpwd());
	}

}
