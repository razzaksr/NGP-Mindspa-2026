public class LograthmicTime
{
    public static int reverse(int number){
        // 8899>> 9(889) >> 99(88)>> 998(8) >> 9988
        String result = "";int reminder=0;
        // number when it becomes < 1, since number/=10>> lograthmic
        while(number>1){
            reminder = number%10;
            result+=reminder;
            number/=10;
        }
        return Integer.parseInt(result);
    }
	public static void main(String[] args) {
		System.out.println(reverse(8899));System.out.println(reverse(543));
	}
}