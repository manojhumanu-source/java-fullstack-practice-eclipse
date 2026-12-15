package encapsulation;
class instagram{
	private String pwd="23@@34";
	public String getpwd(){
		return pwd;
	}
	public void setpwd(String pwd) {
		this.pwd=pwd;
		
	}
}
public class mainclass1 {
	public static void main(String[] args) {
		instagram i1=new instagram();
		
		System.out.println(i1.getpwd());
		i1.setpwd("2sss34");
		System.out.println(i1.getpwd());
	}

}
