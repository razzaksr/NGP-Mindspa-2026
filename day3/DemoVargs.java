class DemoVargs{
	public static void analyse(int... transactions){
		//System.out.println(transactions.length);
		int count = 0, prev=0;
		for(int ngp:transactions){
			if(ngp<prev) count++;
			prev=ngp;
		}
		System.out.println("No of Debits "+count);
	}
	public static void main(String[] pas){
		DemoVargs.analyse(120,89,42,1000);
		DemoVargs.analyse(92,78,5600);
		DemoVargs.analyse(45000,12000,6700,8900,4100,234);
	}
}