package array_playlist_striver;

class longestconsicutivesequenceinarray {
    public int longestConsecutive(int[] nums) {
        int n=nums.length;
        int longest=1;
        if(nums.length==0){
            return 0;
        }
        for(int i=0;i<n;i++){
            int x=nums[i];
            int c=1;
            while(liner(nums,x+1)){
                x=x+1;
                c=c+1;
            }
            longest=Math.max(longest,c);
        }
        return longest;
    }

    public boolean liner(int[] nums,int x){
        int n=nums.length;
        for(int j=0;j<n;j++){
            if(nums[j]==x){
                return true;
            }
        }
        return false;
    }
}
//Check liner(nums, 2):
// The method checks if 2 is in the array.
// 2 is found, so the loop continues.
// Update x and c:
// x = 2.
// c = 2 (sequence so far: [1, 2]).
// 2nd Iteration:
// Check liner(nums, 3):
// The method checks if 3 is in the array.
// 3 is found, so the loop continues.
// Update x and c:
// x = 3.
// c = 3 (sequence so far: [1, 2, 3]).
//ANOTHER
//class Solution {
//    public int longestConsecutive(int[] nums) {
//        int n=nums.length;
//        int lastsmaller=Integer.MIN_VALUE;
//        Arrays.sort(nums);
//        int count=0;
//        int longest=1;
//        if(n==0){
//            return 0;
//        }
//        for(int i=0;i<n;i++){
//            if(nums[i]-1==lastsmaller){
//                count=count+1;
//                lastsmaller=nums[i];
//            }else if(lastsmaller!=nums[i]){
//                count=1;
//                lastsmaller=nums[i];
//            }
//            longest=Math.max(longest,count);
//        }
//        return longest;
//    }
//}