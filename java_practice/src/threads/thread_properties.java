package threads;

public class thread_properties extends Thread {
	public static void main(String[] args) {
		thread_properties c1=new thread_properties();
		System.out.println(c1.getId());
		System.out.println(c1.getName());
		System.out.println(c1.getPriority());
		c1.setName("sahara");
		c1.setPriority(3);
		System.out.println(c1.getName());
		System.out.println(c1.getPriority());
		
	}

}
