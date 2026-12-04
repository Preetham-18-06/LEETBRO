class Solution {
    public int firstMatchingIndex(String s) {
        int n=s.length();
        for(int i=0;i<n;i++)
        {
            char s1=s.charAt(i);
            char s2=s.charAt(n-i-1); 
            if(s1==s2)
            return i;
        }
        return -1;
    }
}