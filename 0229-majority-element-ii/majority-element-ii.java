class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int n = nums.length;
        int cnt1 = 0 , cnt2 = 0;
        int elt1 = Integer.MIN_VALUE , elt2 = Integer.MIN_VALUE;

        for(int i = 0; i < n; i++){
            if(cnt1 == 0 && elt2 != nums[i]){
                cnt1 = 1;
                elt1 = nums[i];
            }
            else if(cnt2 == 0 && elt1 != nums[i]){
                cnt2 = 1;
                elt2 = nums[i];
            }
            else if(nums[i] == elt1){
                cnt1++;
            }
            else if(nums[i] == elt2){
                cnt2++;
            }
            else{
                cnt1--;
                cnt2--;
            }
        }
        cnt1 = 0 ; cnt2 = 0;
        for(int i = 0 ; i < n; i++){
            if(nums[i] == elt1) cnt1++;
            if(nums[i] == elt2) cnt2++;
        }
        int mini = n / 3 + 1;
        List<Integer> result = new ArrayList<>();
        if(cnt1 >= mini) result.add(elt1);
        if(cnt2 >= mini && elt1 != elt2) result.add(elt2);

        return result;
    }
}
