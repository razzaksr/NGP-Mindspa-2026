import java.io.FileInputStream;
import java.io.IOException;
class FileHandle{
	public static void main(String[] arr){
		try(		FileInputStream  fis= new FileInputStream("D:/Course backups/Java/Mindspa NGP7Dec2026/Execution/Assignments.txt")){
		byte[] bytes = new byte[fis.available()];
		fis.read(bytes);
		String content = new String(bytes);
		System.out.println(content);
		}
		catch(IOException io){}
	}
}