package checked_exception;

class phonepeException extends Exception{
	String msg;
	phonepeException(String msg){
		this.msg=msg;
	}
	public String getmsg() {
		return msg;
	}
}

public class upi {
static void checkpin(int pin) throws phonepeException{
	int pin1=535;
	if(pin==pin1) {
		System.out.println("pin is correct");
	}
	else {
		throw new phonepeException(" pin is not correct");
	}
	}
public static void main(String[] args) {
	try {
		checkpin(1342);
	}
	catch(phonepeException e) {
		System.out.println(e.getmsg());
	}
}
	
}

