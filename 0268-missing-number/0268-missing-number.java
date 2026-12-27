class Solution {
    public int missingNumber(int[] nums) {
        int n=nums.length;
        int a=0;
        
        Arrays.sort(nums);
        for(int i=0;i<n;i++){
            if(a==nums[i])
            {
                a++;
            }
            else{
                return a;
            }
        }

       return a; 
    }
}