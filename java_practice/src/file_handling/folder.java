package file_handling;

import java.io.File;

public class folder {
public static void main(String[] args) throws InterruptedException {
	File f1=new File("C:\\Users\\HP\\Desktop\\cole");
	if(f1.mkdirs()) {
		System.out.println("folder created");
	}
	else {
		System.out.println("folder not created");
	}
	if(f1.exists()) {
		System.out.println("folder exists...");
	}
	else {
		System.out.println("folder not exists");
	}
Thread.sleep(2000);
	if(f1.delete()) {
		System.out.println("folder deleted");
	}
	else {
		System.out.println("folder not created");
	}
}
}
