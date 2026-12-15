package system_design;
//prototype design pattern
public class Student {
int stdid;
String stdname;
char sec;
public Student(int stdid, String stdname, char sec) {
	super();
	this.stdid = stdid;
	this.stdname = stdname;
	this.sec = sec;
}
  
public Student clone() {
	try {
		return(Student)super.clone();
	}catch(CloneNotSupportedException e) {
	}
	return null;
}
  public static void main(String[] args) {
	Student org= new Student(123,"abc",'d');
	Student copy=org.clone();
	System.out.println(copy==org);
}
}
