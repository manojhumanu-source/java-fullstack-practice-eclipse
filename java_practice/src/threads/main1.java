package threads;
// not synchronised
class songs{
	static void song1() {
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
	static void song2() {
		for(int i=0;i<=10;i++) {
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			System.out.println("alladsu alladsu");
			}
		}
	}
class thread1 extends Thread{
	public void run() {
		songs.song1();
	}
}
class thread2 extends Thread{
	public void run() {
		songs.song2();
	}
}

public class main1 {
	public static void main(String[] args) {
		thread1 t1= new thread1();
		thread2 t2= new thread2();
		t1.start();
		t2.start();
	}

}
