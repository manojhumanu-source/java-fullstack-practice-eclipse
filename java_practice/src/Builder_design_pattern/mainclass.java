package Builder_design_pattern;

class student{
	int std_id;
	String stdname;
	student(studentbuilder s1){
		this.std_id=s1.std_id;
		this.stdname=s1.stdname;
	}

static class studentbuilder{
	int std_id;
	String stdname;
	public studentbuilder setid(int std_id) {
		this.std_id=std_id;
		return this;
	}
	public studentbuilder setname(String stdname) {
		this.stdname=stdname;
		return this;
	}
	public student build() {
		return new student(this);
	}
}

}

public class mainclass {
	public static void main(String[] args) {
		student s2= new student.studentbuilder().setid(112).setname("dinga").build();
		System.out.println(s2.std_id);
		System.out.println(s2.stdname);
	}

}
