import java.io.DataInputStream;
import java.io.IOException;
class NgpException extends RuntimeException{
	public NgpException(){
		super("Invalid PAN");
	}
}
class CustomNResources{
	public static void main(String[] arr)throws IOException{
		DataInputStream dis = new DataInputStream(System.in);
		String panCard ="";
		try{
			panCard= dis.readLine();
			if(panCard.matches("^[A-Z]{5}[0-9]{4}[A-Z]{1}$"))
			System.out.println("Valid Pan Card");
		else throw new NgpException();
		}
		catch(NgpException ngp){
			System.out.println(ngp);
			panCard= dis.readLine();
			if(panCard.matches("^[A-Z]{5}[0-9]{4}[A-Z]{1}$"))
			System.out.println("Valid Pan Card");
			else System.out.println("Chances are over");
		}
	}
}