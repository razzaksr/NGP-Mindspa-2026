import java.util.Arrays;
public class SortShell
{
    public static void shell(int[] arr){
        int n = arr.length;
        for (int gap = n / 2; gap > 0; gap /= 2) {
            for (int i = gap; i < n; i++) {
                int key = arr[i];
                int j = i;
                while (j >= gap && arr[j - gap] > key) {
                    arr[j] = arr[j - gap];
                    j -= gap;
                }
                arr[j] = key;
            }
        }
    }
	public static void main(String[] args) {
		int[] arr = {10, 30, 5, 15, 20, 90,45,12,10};
		shell(arr);
		System.out.println(Arrays.toString(arr));
	}
}