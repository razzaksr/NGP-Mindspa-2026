interface Markdown{
	// final data member
	double charges=5;
	void apply(int amount);// abstract method
}
class Define implements Markdown{
	public void apply(int amount){
		int fee = (amount>=5000&&amount<10000)?amount+10:amount+30;
		System.out.println(fee);
	}
	public static void main(String[] arr){
		Define def = new Define();
		int amount = 12000;
		// can't change
		// def.charges = (amount>=5000&&amount<10000)?amount+10:amount+30;
		// System.out.println(def.charges);
		def.apply(amount);
	}
}