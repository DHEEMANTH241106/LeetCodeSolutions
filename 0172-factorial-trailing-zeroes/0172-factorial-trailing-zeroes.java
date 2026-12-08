class Solution {
    public int trailingZeroes(int n) {
        int cnt=0;
        int x=n;
        while(n>=5){
            cnt++;
            n=n/5;
        }
        int sum=0;
        for(int i=1;i<=cnt;i++){
            int po=(int)Math.pow(5,i);
            // System.out.println(po);
            sum+=x/po;
        }
        return sum;
    }
}