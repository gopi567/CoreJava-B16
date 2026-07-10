package fileHandling;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class Serialization {
	public static void main(String[] args) throws IOException {
		
	
     Customer c1=new Customer(101, "Raju", 12345467l, 123, 111);
     // System.out.println(c1);
     FileOutputStream fos=new FileOutputStream("C:\\files\\customer.txt");
     ObjectOutputStream oos=new ObjectOutputStream(fos);  //given data converts into Bytecode
                        oos.writeObject(c1);   //write the code 
                        oos.close();
                        fos.close();
                        System.out.println("serailization Done");
     
	}
}
