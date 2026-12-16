import java.util.Arrays;
class FindAccess{
	// member/ nested class
	static class Ignite{
		int[] volume = {1,5,6,-4,10,-5};
	}
}
class DemoNested{
	public static void main(String[] arr){
		FindAccess.Ignite ig=new FindAccess.Ignite();
		System.out.println(Arrays.toString(ig.volume));
	}
}