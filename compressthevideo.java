package array;
import java.util.Scanner;

public class compressthevideo{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int T= sc.nextInt();
        while(T-->0){
            int N=sc.nextInt();
            int[]a=new int[N];
            for(int i=0;i<N;i++){
                a[i]=sc.nextInt();
            }
            int count=1;
        
        
        for(int i=1;i<N;i++){
            if(a[i]!=a[i-1]){
            count++;
            }
        }
        System.out.println(count);
    }
    sc.close();
  }
    
}