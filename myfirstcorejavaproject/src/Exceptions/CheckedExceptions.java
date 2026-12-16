package Exceptions;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class CheckedExceptions {

	public static void main(String[] args) throws IOException, InterruptedException {
		
		File f=new File("C:\\Users\\HP\\Desktop\\UI\\IOException.txt");
		
//		1. if we do not write throws then it is called checked exception(IO Exception) at compile time
//		2. if our file path is incorrect then IOException at runtime.
//		throws is only to satisfy the compiler, doen't handle the exceptions so, abnormal termination
//		boolean status=f.createNewFile();
//		if(status) {
//			System.out.println("File created");
//		}
//		else {
//			System.out.println("file already exists.");
//		}

		FileReader fr=new FileReader(f);
		int n=fr.read();
		while(n!=-1) {
			Thread.sleep(200); // interrupted Exception
			System.out.print((char)n);
			n=fr.read();
		}
	}

}
