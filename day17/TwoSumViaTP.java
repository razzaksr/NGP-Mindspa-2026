import java.util.Scanner;

public class TwoSumViaTP
{
    public static void isEligibleByQuad(int[] arr, int check){
        int size = arr.length;
        for(int index=0;index<size;index++){
            for(int next=index+1;next<size;next++){
                if(arr[index]+arr[next]==check){
                    System.out.println("You are eligible for Loan");return;
                }
            }
        }
        System.out.println("Unable to process your loan request");
    }
    public static void isEligibleByTP(int[] arr, int check){
        int start=0, end = arr.length-1, sum=0;
        while(start<end){
            sum=arr[start]+arr[end];
            if(sum==check) {
                System.out.println("Your loan processed"); return;
            }else if(sum<check) start++;
            else end--;
        }
        System.out.println("Unable to process your loan request");
    }
	public static void main(String[] args) {
	    Scanner scan = new Scanner(System.in);
		int[] balances = {300,600,600,900,1100,1200,1300};
		System.out.println("Enter the EMI amount to check eligiblity ");
		int emi = scan.nextInt();
// 		isEligibleByQuad(balances,emi);
        isEligibleByTP(balances,emi);
		scan.close();
	}
}