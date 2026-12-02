class Solution {
    public boolean isSameAfterReversals(int num) {
        int rev = 0;int seco = 0;
        int original = num;
        while (num!=0){
            int temp = num%10;
            rev = rev*10 + temp;
            num = num/10;
        }

        while (rev!=0){
            int temp = rev%10;
            seco = seco*10 + temp;
            rev = rev/10;
        }

        if (seco == original){
            return true;
        }
        return false;
    }
}