class Solution {
    public boolean checkGoodInteger(int n) {
        int sum=0;
        int sqsum=0;

        while(n>0){
            int ld=n%10;

            sum+=ld;
            sqsum+= ld*ld;

            n=n/10;
        }
        return ((sqsum-sum)>=50);
    }
}