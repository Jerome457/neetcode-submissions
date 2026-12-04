class Solution {
    public int[] countBits(int n) {
        int arr []= new int[n+1];
        int j=1;
        for(int i=1;i<n+1;i++){
            if(i==j*2)
                j=i;
            arr[i]=arr[i-j]+1;
        }
        return arr;
    }
}
