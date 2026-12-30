public class HandsOnRecursion
{
    public static void showSome(int number){
        // base condition
        if(number==0) return;
        System.out.println(number);
        showSome(number-1);// recursive call
        System.out.println("back to "+number); // unwinding, reversing
    }
	public static void main(String[] args) {
		showSome(15);// init
	}
}