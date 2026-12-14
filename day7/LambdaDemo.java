interface NgpRemote{
	int sum(int[] arr);
}
//class LambdaDemo implements NgpRemote{
class LambdaDemo{
	/*public int sum(int[] arr){
		int sum=0;
		for(int each:arr)
			sum+=each;
		return sum;
	}*/
	public static void main(String[] ark){
		//LambdaDemo demo = new LambdaDemo();
		//System.out.println(demo.sum(new int[]{120,45,30,7,89}));

		NgpRemote ngp = (arr)->{
			int sum=0;
			for(int each:arr)
				sum+=each;
			return sum;
		};
		System.out.println(ngp.sum(new int[]{120,45,30,7,89}));
	}
}