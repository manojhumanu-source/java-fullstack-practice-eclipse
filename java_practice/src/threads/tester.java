package threads;

public class tester extends Thread{
public void run() {
	for(int i=0;i<=10;i++) {
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println(i);
	}
}
public class mainclass{
	public static void main(String[] args) {
		tester t1=new tester();
		t1.start();
	}
}
}
