class Solution {
    int f(char c){
        if(c=='A') return 0;
        if(c=='C') return 1;
        if(c=='G') return 2;
        return 3;
    }
    public List<String> findRepeatedDnaSequences(String s) {
        int n = s.length();
        List<String> ans = new ArrayList<>();
        if(n<10) return ans;
        int mask = (1<<20)-1;
        int x = 0;
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<10;i++){
            x = (x<<2) | f(s.charAt(i));
        }
        map.put(x,1);
        for(int i=10;i<n;i++){
            x = ((x<<2)& mask ) | f(s.charAt(i));
            int count = map.getOrDefault(x,0)+1;
            map.put(x,count);
            if(count==2) ans.add(s.substring(i-9,i+1));
        }
        return ans;
    }
}