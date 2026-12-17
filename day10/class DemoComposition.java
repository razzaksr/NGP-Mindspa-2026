class DemoComposition{
	public static void main(String[] arr){
		WebApp.you.watchLater.add("Docker tutorials");
		WebApp.you.watchLater.add("Jenkins tutorials");
		WebApp.you.viewList();
	}
}

class WebApp{
	// member
	static YouTube you = new YouTube();// composition
}