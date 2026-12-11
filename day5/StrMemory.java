class StrMemory{
	public static void main(String[] arr){
		String mySkill = "Java FSD"; // String Pool
		String iTrain = "Java FSD";// String Pool
		System.out.println(mySkill==iTrain);
		String iDeliver = new String("Java FSD");
		System.out.println(iDeliver==iTrain);	
		String iManage = iTrain.intern();// heap
		System.out.println(iManage==iTrain);
	}
}