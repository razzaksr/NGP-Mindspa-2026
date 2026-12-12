// Integer Cache: -127 to 127
class IntCaching{
	public static void main(String[] arr){
		Integer sigma=90;
		// deprecated since jdk9
		//Integer delta = new Integer(90);
		Integer zeta = Integer.valueOf(90);
		System.out.println(sigma==zeta);
		Integer sports = 210;
		Integer magna  = 210;
		// due to cache exceeds
		System.out.println(sports==magna);
		System.out.println(sports.equals(magna));
	}
}