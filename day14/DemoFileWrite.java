import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;
class DemoFileWrite{
	public static void main(String[] arr)throws IOException{
		//File myFile = new File("D:/Course backups/Java/Mindspa NGP7Dec2026/Execution/day13/Cassandra.doc");
		File myFile = new File("Cassandra.doc");
		Scanner scan = new Scanner(System.in);
		FileOutputStream fos = new FileOutputStream(myFile);
		String content = scan.nextLine();
		fos.write(content.getBytes());
		fos.close();
	}
}