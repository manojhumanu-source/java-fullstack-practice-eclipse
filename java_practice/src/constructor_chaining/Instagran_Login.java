package constructor_chaining;

public class Instagran_Login {
	String username;
	String email;
	String password;
	public Instagran_Login(String username) {
		this(username,"manoj23@gmail.com");
	}
	public Instagran_Login(String username,String email) {
		this(username,email,"Abc@1207");
	}
	public Instagran_Login(String username, String email, String password) {
		this.username = username;
		this.email = email;
		this.password = password;
	}
	public static void main(String[] args) {
		Instagran_Login l1=new Instagran_Login("mans1212");
		System.out.println(l1.username+" "+l1.email+" "+l1.password);
		Instagran_Login l2=new Instagran_Login("manoj","man@gmail.com","ma$21s");
		System.out.println(l2.username+" "+l2.password+" "+l2.email);
		
	}
	
}
