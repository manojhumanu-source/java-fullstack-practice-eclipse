package checked_exception;
class gpaypwdException extends Exception{
	String pass;
	gpaypwdException(String pass){
		this.pass=pass;
	}
	public String getmsg() {
		return pass;
	}
	
}
public class password {
	static void pss() throws gpaypwdException{
	String pass="abcdef12";
	if(pass.length()>=8) {
		System.out.println("password is strong");
	}
	else {
		throw new gpaypwdException("password is weak");
	}
	}
	public static void main(String[] args) {
		try {
			pss();
	}
		catch(gpaypwdException e) {
			System.out.println(e.getMessage());
		}
	}
}
