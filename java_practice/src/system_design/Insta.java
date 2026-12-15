package system_design;

public class Insta {
	private static Insta login;
	private Insta() {
		System.out.println("the user loggedin");
	}
	public static Insta getInstance() {
		if(login==null) {
			login=new Insta();
		}
		return login;
	}
	
	class user{
		public static void main(String[] args) {
			Insta i1= Insta.getInstance();
			System.out.println(i1);
			Insta i2=Insta.getInstance();
			System.out.println(i2);
			System.out.println(i1==i2);
		}
	}

}
