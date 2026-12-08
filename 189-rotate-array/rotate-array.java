class Solution {
    public void rotate(int[] nums, int k) {
       int n=nums.length;
       k=k%n;
       int temp[]=new int[n];
       for(int i=0;i<n;i++){
        int newIndex=(i+k)%n;
        temp[newIndex]=nums[i];
       }
       int i=0;
       for(int x:temp){
       nums[i]=x;
       i+=1;
       }
    }
}