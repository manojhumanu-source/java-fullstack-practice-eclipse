package encapsulation;
class digilocker{
	private int secpin=232345;
	public int getpwd(){
		return secpin;
	}
	public void setpwd(int secpin) {
		this.secpin=secpin;
		
	}
}
public class mainclass3{
	public static void main(String[] args) {
		digilocker i1=new digilocker();
		
		System.out.println(i1.getpwd());
		i1.setpwd(343323);
		System.out.println(i1.getpwd());
	}

}
