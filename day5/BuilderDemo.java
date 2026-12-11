class BuilderDemo{
	public static void main(String[] arr){
		//StringBuilder builder = new StringBuilder(10);// initial capacity
		StringBuilder builder = new StringBuilder();// 16
		builder.ensureCapacity(20);
		System.out.println(builder.capacity());
		builder.append("Razak Mohamed Shahul ");
		builder.trimToSize();// capacity to current leng
		System.out.println(builder.capacity());
	}
}