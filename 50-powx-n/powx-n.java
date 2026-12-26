class Solution {
    public double myPow(double x, int n) {
        double ans=fun(x,n);
        return n<0?1/ans:ans;
    }
    private double fun ( double x , int n){
        if( n==0)return 1; 
        if ( n==1)return x;
        double val = fun(x, n/2);
        if(n%2==0)return val*val;
        else{
            return val*val*x;
        }
    }
}