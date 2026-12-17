class DemoMultiLevel{
	public static void main(String[] arr){
		App app = new App
			("sabari@gmail.com","Sabarinathan","sabari123");
		app.viewList();// youtube
		app.remove("fde tutorial");// app
	}
}
class App extends YouTube{
	public App(String email,String full,String pass){
		super(email,full,pass);
		watchLater.add("FDE Tutorial");
		watchLater.add("Power Bi Tutorial");
		watchLater.add("Kubernetes crash course");
	}
	public void remove(String video){
		if(watchLater.contains(video)) {
			watchLater.remove(video);
			System.out.println(video+" has unsaved");
		}else System.out.println(video+" not found");
	}
}