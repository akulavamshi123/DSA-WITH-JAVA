
// import java.util.Arrays;

// class twosum{
//     public static void main(String[] args) {
//         int arr[]={2,4,5,1,7,8};
//         int ans[]=new int[2];
//         int target=5;
//         int l=0;
//         int r=arr.length-1;
//         int sum=0;
//         while(l<r){
//             sum=arr[l]+arr[r];
//             if(sum==target){
//                 ans[0]=l;
//                 ans[1]=r;
//                 break;

//             }else if(sum<target){
//                 l++;
//             }else{
//                 r--;
//             }
//         }
//         System.err.println(""+Arrays.toString(ans));
//     }
// }


//brute force


import java.util.*;

class twoSum {

    public static void main(String[] args) {
        int[] nums = {2, 7, 11, 15};
        int target = 9;
        int[] result=twoSum(nums, target);
        System.out.println(Arrays.toString(result));
    
    }

    public static int[] twoSum(int[] nums, int target) {

        for(int i = 0; i < nums.length; i++) {
            for(int j = i + 1; j < nums.length; j++) {

                if(nums[i] + nums[j] == target) {
               return new int[]{i,j};
                }
            }
        }
        return new int[]{-1,-1};
    }
}