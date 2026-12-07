class Solution {
    public boolean judgeSquareSum(int c) {
        long left=0,right=(long)(Math.sqrt(c));
        boolean is_true=false;
        while(left<=right){
            long sq=left*left+right*right;
            if(sq==c){
            is_true=true;
            break;
            }
            else if(sq<c)
            {
                left+=1;
            }
            else{
                right-=1;
            }
        }
        return is_true;
    }
}