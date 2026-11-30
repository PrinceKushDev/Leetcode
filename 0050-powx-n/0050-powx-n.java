class Solution {
    public double myPow(double x, int n) {
        double ans = 1.0;
        long powerOfx = n;
        if(powerOfx < 0){
            powerOfx *= -1;
        }
        while(powerOfx > 0){
            if(powerOfx % 2 == 0){
                x = x * x;
                powerOfx /= 2;
            }else{
                ans = ans * x;
                powerOfx -= 1;
            }
        }
        if(n < 0){
            ans = 1.0 / ans;
        }
        return (double) ans;
    }
}