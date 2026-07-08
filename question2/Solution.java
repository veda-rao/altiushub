package altiushub.question2;

// import java.util.*;

public class Solution {
    public static int rob(int[] nums) {
        int ans1 = 0;
        int ans2 = 0;

        for(int i=0;i<nums.length;i++){
            if(i%2==0){
                ans1 += nums[i];
            }
            else{
                ans2 += nums[i];
            }
        }
        return Math.max(ans1,ans2);
    }
    // public static void main(String[] args) {

    //     Scanner sc = new Scanner(System.in);
    //     int n = sc.nextInt();
    //     int[]nums = new int[n];
    //     for(int i=0;i<n;i++){
    //         nums[i] = sc.nextInt();
    //     }
    //     sc.close();
    //     System.out.println(rob(nums));
    // }
}
