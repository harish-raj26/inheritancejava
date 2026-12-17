import java.util.Scanner;
import java.util.Arrays;
public class arrays1{
    public static void main(String[] args) {
        double[] nums={2.0,3.5,6,9,8.9};
        Scanner sc=new Scanner(System.in);
        int start=sc.nextInt();
        int stop=sc.nextInt();

        int[] newarr = Arrays.copyOfRange(nums,start,stop);

    }
}