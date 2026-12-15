package file_handling;

import java.io.File;
import java.io.IOException;

public class filesss {
public static void main(String[] args) throws IOException {
	File f1=new File("C:\\Users\\HP\\Desktop\\col.txt");
	if(f1.createNewFile()) {
		System.out.println("file created");
	}
	else {
		System.out.println("file not created");
	}
}
}
