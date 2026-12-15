package encapsulation;
class phonepe{
	private int upipin=232345;
	public int getpwd(){
		return upipin;
	}
	public void setpwd(int upipin) {
		this.upipin=upipin;
		
	}
}
public class mainclass2 {
	public static void main(String[] args) {
		phonepe i1=new phonepe();
		
		System.out.println(i1.getpwd());
		i1.setpwd(908989);
		System.out.println(i1.getpwd());
	}

}
