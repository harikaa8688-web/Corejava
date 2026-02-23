package Filehandle23;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class SerializationTest {

	public static void main(String[] args) throws IOException {
		
		Customer23 c1 = new Customer23(12, "Harika", 2473478l, 123, 111);
		
		System.out.println(c1);
		
		FileOutputStream fos = new FileOutputStream("C:\\Users\\91738\\OneDrive\\Documents\\Downloads\\Applietech\\java.txt");
		
		ObjectOutputStream oos = new ObjectOutputStream(fos);
		
		                   oos.writeObject(c1);
		                   oos.close();
		                   fos.close();
	}
}
