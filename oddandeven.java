package twodarray;

public class oddandeven {

	public static void main(String[] args) {
		int[][] arr = {
	            {10, 20, 30},
	            {40, 51, 60},
	            {71, 80, 90}
	        };

	        int even = 0;
	        int odd = 0;

	        for (int i = 0; i < arr.length; i++) {
	            for (int j = 0; j < arr[i].length; j++) {

	                if (arr[i][j] % 2 == 0) {
	                    even++;
	                } else {
	                    odd++;
	                }
	            }
	        }

	        System.out.println("Even Count: " + even);
	        System.out.println("Odd Count: " + odd);
	}

}
