class Solution {
    public int findComplement(int n) {
        if(n==0) return 1;
        int len = Integer.toBinaryString(n).length();
        return n^((1<<len)-1);
    }
}