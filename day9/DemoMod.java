package day9;
// import day8.Alpha;
import day8.Cosmo;
class DemoMod{
	public static void main(String[] check){
		// default class cannot accessed even though import
		// Alpha alpha = new Alpha();
		// alpha.view();
		Cosmo cos = new Cosmo(); cos.view();
		//cos.arr[0]+=2; // protected cannot be accessed outside package
		cos.view();
	}
}
class HandsOnMod extends Cosmo{
	public static void main(String[] chk){
		HandsOnMod mod = new HandsOnMod();
		mod.arr[1]-=4;
		mod.view();
	}

}