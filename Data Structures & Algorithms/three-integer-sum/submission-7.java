class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        //since sum of three numbers must be 0, one element will be the TwoSum of the other 2
        //O(n^2)
        //sort the input array + 2 pointer 

        Arrays.sort(nums);
        List<List<Integer>> threesum = new ArrayList<>();

        for(int i=0;i<nums.length-2;i++){
            if(i>0 && nums[i]==nums[i-1]) continue; //skip all duplicate is 
            // so that duplicates dont come in result array

            int l = i+1;
            int r = nums.length-1;
            while(l<r){
                int sum = nums[i] + nums[l] + nums[r];
                if(sum==0){
                    threesum.add(Arrays.asList(nums[i],nums[l],nums[r]));
                    l++;r--;
                    while(l<r && nums[l]==nums[l-1]) l++; //skip all duplicate ls
                    while(l<r && nums[r] == nums[r+1]) r--;
                    //skip all duplicate rs
                }

                else if(sum>0) r--;
                else l++;

            }
        }
        return threesum;
    }
}
