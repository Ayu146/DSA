class Solution {
    public int majorityElement(int[] nums) {
        int n =nums.length;
        int candidate = 0;
        int vote = 0;
        for(int i=0;i<n;i++){
            if(vote ==0){
                candidate = nums[i];
                vote = 1;

            }else if (nums[i]==candidate ){
                vote++;
            }else{
                vote--;
            }
            
        }
        return candidate;
        
    }
}