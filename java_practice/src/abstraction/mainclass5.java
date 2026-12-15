package abstraction;



interface Films{
	void watch();
}
class Comedy implements Films{
	public void watch() {
		System.out.println("comedy");
	}
}
class Romantic implements Films{
	public void watch() {
		System.out.println("romantic");
	}
}
class Action implements Films{
	public void watch() {
		System.out.println("action");
	}
}
class Stimulaator{
	static void select(Films f) {
		f.watch();
	}
}


public class mainclass5 {
	public static void main(String[] args) {
		Comedy c=new Comedy();
		Romantic r=new Romantic();
		Action a=new Action();
		Stimulaator.select(c);
		Stimulaator.select(r);
		Stimulaator.select(a);
		
	}
}
