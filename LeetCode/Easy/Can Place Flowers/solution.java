class Solution {
    public boolean canPlaceFlowers(int[] nums, int n) {
        int len = nums.length;
        if(n == 0) return true;

        for(int i = 0 ; i< nums.length; i++)
        {
            if(nums[i] == 0)
            {
                boolean leftkhali = (i == 0 || nums[i-1]== 0);
                boolean rightkhali =((i == nums.length-1) || nums[i+1] == 0);
                if(leftkhali && rightkhali)
                {
                    nums[i] = 1;
                    n--;
                     if(n == 0) return true;
                }   
            } 
        }
        return false;   
    }
}