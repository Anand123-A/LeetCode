// 2 ms | 42.6 MB
class Solution {
    public int smallestNumber(int n, int t) {
        while(true){
            int product = 1;
            int num = n;

        while (num > 0){
            int digit = num % 10;
            product *= digit;
            num = num / 10;
        }

        if(product % t == 0){
            return n;
        }
        
        n++;
        }
    }
}