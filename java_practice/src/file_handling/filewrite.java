package file_handling;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class filewrite {
public static void main(String[] args) throws IOException {
	File f1=new File("C:\\Users\\HP\\Desktop\\col.txt");
	FileWriter fr=new FileWriter(f1,true);
	fr.write("hiiiiii");
	fr.write("guyssss");
	fr.write("henge");
	fr.flush();
	System.out.println("data is written");
}
}
