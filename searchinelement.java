package twodarray;

public class searchinelement {

	public static void main(String[] args) {
		 int[][] arr = {
		            {10, 20, 30},
		            {40, 50, 60},
		            {70, 80, 90}
		        };

		        int target = 50;
		        boolean found = false;

		        for (int i = 0; i < arr.length; i++) {
		            for (int j = 0; j < arr[i].length; j++) {

		                if (arr[i][j] == target) {
		                    System.out.println("Element found at Row: "
		                            + (i + 1) + ", Column: " + (j + 1));
		                    found = true;
		                }
		            }
		        }

		        if (!found) {
		            System.out.println("Element not found");

	}

}
}
