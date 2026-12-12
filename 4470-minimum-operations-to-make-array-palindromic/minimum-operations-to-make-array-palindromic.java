class Solution {
    private Map<Integer,Integer> parent=new HashMap<>();
    public int minOperations(int[] nums) {
        int l=0,r=nums.length-1;
        int count=0;

        while(l<r)
        {
            if(nums[l]!=nums[r]){
                int rootL=find(nums[l]);
                int rootR=find(nums[r]);

                if(rootL != rootR){
                    parent.put(rootL, rootR);
                    count++;
                }
            }
            l++;
            r--;
        }
        return count;
    }

    private int find(int x)
    {
        parent.putIfAbsent(x,x);
        if(parent.get(x)!=x)
        parent.put(x,find(parent.get(x)));
            return parent.get(x);
    }
}