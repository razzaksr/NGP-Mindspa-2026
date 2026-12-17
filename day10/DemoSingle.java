import java.util.ArrayList;
class Google{
	String email, fullName, password;
	public Google(){
		System.out.println("Welcome to Google Community");
	}
}
class YouTube extends Google{
	protected ArrayList<String> watchLater;
	public YouTube(){
		System.out.println("Welcome to Learning Hub");
		watchLater = new ArrayList<String>();
	}
	public YouTube(String email, String fullName, String pass){
		System.out.println("Welcome to Learning Hub");
		watchLater = new ArrayList<String>();
		super.email = email;super.fullName = fullName;super.password=pass;
	}
	public void save(String video){
		watchLater.add(video);
		System.out.println(video+" has saved");
	}
	public void viewList(){
		System.out.println(fullName+"'s watch list ");
		System.out.println(watchLater);
	}
}
class DemoSingle{
	public static void main(String[] ar){
		YouTube you = new YouTube(
			"razaksrmd@gmail.com",
			"Razak Mohamed",
			"1213243"
		);
		you.save("Compatia A+ Crash Course");
		you.save("EC Council's Ethical Hacker complete tutorial");
		you.viewList();
	}
}