import java.util.Arrays;
class DemoDefense{
	public static void main(String[] ar){
		String[] og = new String[]{"leap","meta"};
		Apps app=new Apps("Whatsapp",og,20);
		
		og[0] = "microsoft";
		//System.out.println(Arrays.toString(og));// microsoft, meta
		//System.out.println(Arrays.toString(app.getDeveloper()));// leap, meta

		app.getDeveloper()[1]="mindspa";
		System.out.println(Arrays.toString(og));//microsoft, meta
		System.out.println(Arrays.toString(app.getDeveloper()));// 
	}
}
final class Apps{
	private final String name, developer[];
	private final int duration;
	// without defensive
	/*public Apps(String name,String developer[],int duration){
		this.name = name;
		this.developer = developer;// direct reference
		this.duration = duration;
	}*/
	// with defensive
	public Apps(String name,String developer[],int duration){
		this.name = name;
		this.developer = Arrays.copyOf(developer,developer.length);
		this.duration = duration;
	}
	public String getName(){return name;}
	// without defensive
	//public String[] getDeveloper(){return developer;}
	public String[] getDeveloper(){return Arrays.copyOf(developer,developer.length);}
	public int getDuration(){return duration;}
}
