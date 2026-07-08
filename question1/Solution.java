package altiushub.question1;

// import java.util.*;
public class Solution {
    public static int search(int[] nums, int target) {
        int ans = -1;
        int n = nums.length;

        int low = 0;
        int high = n-1;

        while(low<=high){
            int mid = low + (high-low)/2;
            if(nums[mid]==target){
                ans = mid;
                break;
            }
            else if(nums[mid]<=nums[high]){ // right sorted 
                if(target>=nums[mid] && target<=nums[high]){
                    low = mid+1;
                }
                else{
                    high =mid-1;
                }
            }
            else{//left sorted
                if(target>=nums[low] && target<=nums[mid]){
                    high = mid-1;
                }
                else{
                    low = mid+1;
                }
            }

        }
        return ans;
    }
    // public static void main(String[]args){
    //     Scanner sc = new Scanner(System.in);

    //     int n = sc.nextInt();
    //     int[]nums = new int[n];
    //     for(int i=0;i<n;i++){
    //         nums[i] = sc.nextInt();
    //     }
    //     int target = sc.nextInt();
    //     sc.close();
    //     System.out.println(search(nums, target));
    // }
}