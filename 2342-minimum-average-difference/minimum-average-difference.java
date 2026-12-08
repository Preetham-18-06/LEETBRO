class Solution {
    public int minimumAverageDifference(int[] nums) {
        long n=nums.length,sum1=0,sum2=0,avg1=0,avg2=0,absoluteValue=0;
        long ttlSum=0;
        long min=Integer.MAX_VALUE,ans=0;
        if(n==0)
        return 0;
        else if(n==1)
        return 0;
        for(int x:nums)
        ttlSum+=x;

        for(int i=0;i<n;i++){
            sum1+=nums[i];
            sum2=ttlSum-sum1;
            avg1=sum1/(i+1);
            if(i==n-1)
                avg2=0;
            else 
                avg2=sum2/(n-i-1);
            absoluteValue=Math.abs(avg1-avg2);
            if(absoluteValue<min){
                ans=i;
                min=Math.min(min,absoluteValue);
            }
        }
        return (int)ans;
    }
}