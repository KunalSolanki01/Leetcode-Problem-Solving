class DSU {
    int n;
    int[] par, size;
    DSU(int n) {
        this.n = n;
        par = new int[n];
        size = new int[n];
        for (int i = 0; i < n; i++) {
            par[i] = i;
            size[i] = 1;
        }
    }
    int find(int x) {
        if (par[x] == x) return x;
        return par[x] = find(par[x]);
    }
    void union(int x, int y) {
        int a = find(x);
        int b = find(y);
        if (a == b) return;
        if (size[a] < size[b]) {
            int t = a;
            a = b;
            b = t;
        }
        par[b] = a;
        size[a] += size[b];
    }
}
class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        DSU dsu = new DSU(n);
        for (List<Integer> p : pairs) {
            dsu.union(p.get(0), p.get(1));
        }
        Map<Integer, List<Integer>> mp = new HashMap<>();
        for (int i = 0; i < n; i++) {
            int r = dsu.find(i);
            if (!mp.containsKey(r)) {
                mp.put(r, new ArrayList<>());
            }
            mp.get(r).add(i);
        }
        char[] arr = s.toCharArray();
        for (List<Integer> idx : mp.values()) {
            List<Character> ch = new ArrayList<>();
            for (int i : idx) {
                ch.add(arr[i]);
            }
            Collections.sort(ch);
            for (int i = 0; i < idx.size(); i++) {
                arr[idx.get(i)] = ch.get(i);
            }
        }
        return new String(arr);
    }
}