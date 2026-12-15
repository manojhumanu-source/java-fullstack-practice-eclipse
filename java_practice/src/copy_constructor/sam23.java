package copy_constructor;

public class sam23 {
	String n;
	int id;
	
	sam23(String n,int id){
		this.n=n;
		this.id=id;
	}
	
	sam23(sam23 s1){
		this.n=s1.n;
		this.id=s1.id;
	}

	@Override
	public String toString() {
		return "sam23 [n=" + n + ", id=" + id + "]";
	}
	
	public static void main(String[] args) {
		sam23 n= new sam23("bob",12);
		System.out.println(n);
		sam23 n1=new sam23(n);
		System.out.println(n1);
		System.out.println(n==n1);
	}

}
