import java.io.IOException;
class DemoSingleTon{
	public static void main(String[] ar)throws IOException, InterruptedException{
//		Perform p1=new Perform();System.out.println(p1.getCtc(0));
//		Perform p2=new Perform();System.out.println(p2.getCtc(4));
		Perform p1=Perform.getObj();System.out.println(p1.getCtc(0));
		Perform p2=Perform.getObj();System.out.println(p2.getCtc(4));

		Runtime run = Runtime.getRuntime();
		Thread.sleep(2000);
		Process pro = run.exec("mspaint");// IOException
		Thread.sleep(2000);
		pro = run.exec("calc");// IOException

	}
}

class Perform{
	// single ton
	private static Perform obj= new Perform();
	public static Perform getObj(){return obj;}
	private final double[] ctc = {1.2,5.6,9.1,2.4,8.2,1.8};
	public double getCtc(int index){
		return (index>=0&&index<ctc.length)?ctc[index]:-1;
	}
	private Perform(){}
}