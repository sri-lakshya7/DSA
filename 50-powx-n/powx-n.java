class Solution {
    public double myPow(double x, int n) {
        if (x == 1 || x == 0) return x;
        if (x == -1) return (n%2 == 0)?x*x:x;
        if (n == 0) return 1;

        double num = myPow(x, Math.abs(n/2));
        num = num * num;
        if (n % 2 != 0) num = num * x;
        if (n < 0) num = 1 / num;
        return num;
    }
}