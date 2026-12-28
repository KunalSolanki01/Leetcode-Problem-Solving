class Solution {
    public int concatenatedBinary(int n) {
        StringBuilder sb = new StringBuilder();
        for(int i=1;i<=n;i++){
            sb.append(Integer.toBinaryString(i));
        }
        long val = 0;
        int mod = 1000000007;
        for(int i=0;i<sb.length();i++){
            int bit = sb.charAt(i)-'0';
            val = (val*2+bit)%mod;
        }
        return (int)(val%1000000007);
    }
}