package Filehandle23;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class ReadFile23 {
	
	public static void main(String[] args) throws IOException {
		
		File file = new File("C:\\Users\\91738\\OneDrive\\Documents\\Downloads\\Applietech\\test.txt");
		
		FileReader fr = new FileReader(file);
		
		BufferedReader br= new BufferedReader(fr);
		
		           String line = br.readLine();
		           
		           while(line!=null) {
		        	   System.out.println(line);
		        	   line=br.readLine();
		           }
		           br.close();
		           fr.close();
	}

}
