class Solution {
    public boolean isPalindrome(int x) {
        int rev=0,num;
        num=x;
        while(x!=0)
        {
            rev=10*rev+x%10;
            x=x/10;
        }
        if(num<0)
            return false;
           return num==rev;
    }
}