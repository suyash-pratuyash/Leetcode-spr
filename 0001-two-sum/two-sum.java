class Solution {
    public int[] twoSum(int[] nums, int target) {
      int n = nums.length;
      Map<Integer, Integer> numMap = new HashMap<>();

      for(int i = 0; i < n; i++){
        int comp = target - nums[i];
        if(numMap.containsKey(comp) && numMap.get(comp)!=i){
            return new int[]{i,numMap.get(comp)};
        }
        numMap.put(nums[i], i);
      }  
      return new int[]{};
    }
}
