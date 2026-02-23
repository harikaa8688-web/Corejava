package Filehandle23;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class DeSerialization23 {

	public static void main(String[] args) throws IOException, ClassNotFoundException {
		FileInputStream fis = new FileInputStream("C:\\Users\\91738\\OneDrive\\Documents\\Downloads\\Applietech\\java.txt");
		ObjectInputStream ois = new ObjectInputStream(fis);
		 
		       Object obj = ois.readObject();
		       
		       Customer23 c= (Customer23)obj;
		       System.out.println(c);
		       ois.close();
		       fis.close();
		
	}
}
