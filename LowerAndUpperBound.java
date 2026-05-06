import java.util.*;

public class LowerAndUpperBound {

    static int lowerBound(int[] nums,int x){
        int ans = nums.length; // default ans when condition does not hit means theres no nums[i] i.e, >= target
        int low = 0;
        int high = nums.length-1;
        while(low <= high){
            int mid = low + (high-low)/2;
            if(nums[mid] >= x){
                ans = mid;
                high = mid-1;
            } else {
                low = mid+1;
            }
        }

        // return only nums[ans] if you want the lower-bound
        return ans; // if you want just index of lower-bound
    }

    static int upperBound(int[] nums,int x){
        int ans = nums.length; // default ans when condition does not hit means theres no nums[i] i.e, > target
        int low = 0;
        int high = nums.length-1;
        while(low <= high){
            int mid = low + (high-low)/2;
            if(nums[mid] > x){
                ans = mid;
                high = mid-1;
            } else {
                low = mid+1;
            }
        }

        // return only nums[ans] if you want the lower-bound
        return ans; // if you want just index of lower-bound
    }
    public static void main(String[] args){
        int[] arr = {1,2,3,4,6,6,8,11};
        System.out.println(upperBound(arr, 6));
        System.out.println(upperBound(arr, 7));
        System.out.println(upperBound(arr, -1));
        System.out.println(upperBound(arr, 100));
    }
}
