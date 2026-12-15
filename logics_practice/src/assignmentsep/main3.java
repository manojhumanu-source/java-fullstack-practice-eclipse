package assignmentsep;

public class main3 {
	public static void main(String[] args) {
		String s="java is easy";
	
		String[] x=s.split(" ");
		for(int i=x.length-1;i>=0;i--)
		{
			System.out.print(x[i]+" ");
		}
	}

}
//reverse sentence