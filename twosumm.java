package array;

public class twosumm {

	public static void main(String[] args) {
		int[] numbers = {2, 7, 11, 15};
        int target = 9;
        int i = 0;
        int j = numbers.length - 1;
        while (i < j) {
            int ans = numbers[i] + numbers[j];
            if (ans == target) {
                System.out.println("Indices: " + (i + 1) + ", " + (j + 1));
                break;
            }
            else if (ans > target) {
                j--;
            }
            else {
                i++;
            }
        }
	}
}
