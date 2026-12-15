package encapsulation;
class whatsapp{
	private String pwd="23@@34";
	public String getpwd(){
		return pwd;
	}
	public void setpwd(String pwd) {
		this.pwd=pwd;
		
	}
}
public class mainclass6 {
	public static void main(String[] args) {
		whatsapp i1=new whatsapp();
		
		System.out.println(i1.getpwd());
		i1.setpwd("2sss34");
		System.out.println(i1.getpwd());
	}

}
