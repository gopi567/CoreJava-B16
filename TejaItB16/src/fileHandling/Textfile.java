package fileHandling;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Textfile {
	
	public static void main1(String[] args) throws IOException {
		
		//write
		File file=new File("C:\\files\\test.txt");// to provide the path location
		FileWriter fw=new FileWriter(file); //to write the content in file 
		BufferedWriter bw=new BufferedWriter(fw);
		bw.write("Teja It");
		bw.newLine();
		bw.write("your Java Stop!");
		bw.write("vijayawada");
		fw.write("Teja it");
		fw.write("your java Stop!");
		bw.close();
		fw.close();
		System.out.println("file created successfully ");
		
	}
	public static void main(String[] args) throws IOException {
		File file=new File("C:\\files\\test.txt");
		FileReader fr=new FileReader(file);
		BufferedReader br=new BufferedReader(fr);
		            String line= br.readLine();
		            while(line!=null){      //teja it
		            	System.out.println(line);
		            	 line= br.readLine();
		            	
		            }
		            br.close();
		            fr.close();
		
	}

	
	
	
}
