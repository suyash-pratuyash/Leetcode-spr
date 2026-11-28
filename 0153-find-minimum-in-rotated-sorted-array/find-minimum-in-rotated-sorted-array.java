class Solution {
    public int findMin(int[] nums) {
        int n = nums.length -1;
        int l = 0;
        int r = n;
        int last = nums[n];

        while( l<r){
            int mid = (l+r)/2;

            if(nums[mid] > last){
                l = mid+1;
            }
            else{
                r = mid;
            }
        }
        return nums[l];
    }
}
