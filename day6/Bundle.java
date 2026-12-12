import java.util.Scanner;
class Bundle{
	public static void main(String[] arr)throws InterruptedException{
		String[] ctc = {"4.5","2.1wew","9.2","25.6"};
		int index=0;double pack=0;
		Scanner ngp = new Scanner(System.in);
		try{
		System.out.println("enter the index ");
		index = ngp.nextInt();
		// auto boxing
		pack =Double.parseDouble(ctc[index]);
		}catch(ArrayIndexOutOfBoundsException | NumberFormatException aio){
			aio.printStackTrace();
			System.out.println("index must be 0 to "+(ctc.length-1)+" except 1");
		index = ngp.nextInt();
		// auto boxing
		pack =Double.parseDouble(ctc[index]);
		}
		pack=(pack>5.0&&pack<=10)?pack-(pack*0.100):(pack>10)?pack-(pack*0.300):pack;
		System.out.println("After deduction ");
		Thread.sleep(5000);
		System.out.println(pack);
	}
}