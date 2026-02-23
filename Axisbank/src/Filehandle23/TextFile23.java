package Filehandle23;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class TextFile23 {

	public static void main(String[] args) throws IOException  {
		
		File file = new File("C:\\Users\\91738\\OneDrive\\Documents\\Downloads\\Applietech\\test.txt");
		
		FileWriter fw=new FileWriter(file);
		
		BufferedWriter bw = new BufferedWriter(fw); // buetification
		
		               bw.write("Harry Potter");
		               bw.newLine();
		               bw.write("Expecto patronum spell..");
		               bw.newLine();
		               bw.write("Hogward...");
		               bw.newLine();
		               bw.write("Griffindor");
		               bw.close();
		               fw.close();
		               System.out.println("Created file successfully..");
		
	}
}
