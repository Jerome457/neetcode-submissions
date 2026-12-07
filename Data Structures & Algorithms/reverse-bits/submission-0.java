class Solution {
    public int reverseBits(int n) {
        int c=0;
        for(int i=0;i<32;i++){
            int a=n&0x1;
            c=c<<1;
            if(a==1)
                c|=1;
            n=n>>1;
        }
        return c;
    }
}
