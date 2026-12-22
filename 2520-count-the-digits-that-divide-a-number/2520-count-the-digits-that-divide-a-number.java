class Solution {
    public int countDigits(int num) 
    {
        int nums = num;
        int result = 0;
       
        while(nums > 0)
        {
            
            int i = nums%10;

            if(num%i == 0)
            {
                result++;
            }
            nums = nums/10;

        }
        return result;
    }
}