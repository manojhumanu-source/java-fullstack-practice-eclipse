package threads;
//  synchronised
class songs24{
	synchronized  static void song1() {
		for(int i=0;i<=10;i++) {
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			System.out.println("munjane manjalli");
			}
		}
	synchronized static void song2() {
		for(int i=0;i<=10;i++) {
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				
			}
			System.out.println("alladsu alladsu");
			}
		}
	}
class thread12 extends Thread{
	public void run() {
		songs24.song1();
	}
}
class thread13 extends Thread{
	public void run() {
		songs24.song2();
	}
}

public class main2 {
	public static void main(String[] args) {
		thread12 t1= new thread12();
		thread13 t2= new thread13();
		t1.start();
		t2.start();
	}

}
