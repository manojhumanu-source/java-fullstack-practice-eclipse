package encapsulation;
class googlepay1{
	private String pwd="23@@34";
	
	public String getpwd()
	{
		return pwd;
	}
	public void setpwd(String pwd) 
	{
		this.pwd=pwd;
		
	}
}
public class Main7 {
	public static void main(String[] args) {
		googlepay1 i1=new googlepay1();
		
		System.out.println(i1.getpwd());
		i1.setpwd("2sss34");
		System.out.println(i1.getpwd());
	}

}
