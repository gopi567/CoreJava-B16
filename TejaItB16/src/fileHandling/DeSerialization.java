package fileHandling;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class DeSerialization {
	
	public static void main(String[] args) throws IOException, ClassNotFoundException {
	
		
		FileInputStream fis=new FileInputStream("C:\\files\\customer.txt");
		ObjectInputStream ois=new ObjectInputStream(fis);
		                  Object obj=ois.readObject();
		                  System.out.println(obj);
		                  ois.close();
		                  fis.close();

	}

}
