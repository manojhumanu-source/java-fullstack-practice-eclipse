package threads;

 class demo implements Runnable{
	public void run() {
		for(int i=1;i<=10;i++) {
			
				try {
					Thread.sleep(1000);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			System.out.println(i);
		}
	}

}
public class mainclass{
	public static void main(String[] args) {
		demo d1= new demo();
		Thread t1=new Thread(d1);
		t1.start();
		
	}
}