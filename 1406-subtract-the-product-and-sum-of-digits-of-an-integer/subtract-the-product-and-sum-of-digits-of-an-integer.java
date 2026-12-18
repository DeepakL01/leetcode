class Solution {
    public int subtractProductAndSum(int n) {
        int rev=0,x=1;
        while(n!=0)
        {
            rev=rev+n%10;
            x=x*(n%10);
            n=n/10;
        }
        return x-rev;
    }
}