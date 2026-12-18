package array;
import java.util.*;
public class maximum {

	public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in);
	        int T = sc.nextInt();
	        while (T-- > 0) {
	            int N = sc.nextInt();
	            int[] A = new int[N];
	            for (int i = 0; i < N; i++) {
	                A[i] = sc.nextInt();
	            }
	            int max=0;
	            
	            for(int i=1;i<N;i++){
	                if(A[i]>max){
	                    max=A[i];
	                }
	            }
	          System.out.println(max);
		}
		sc.close();

	}

}
