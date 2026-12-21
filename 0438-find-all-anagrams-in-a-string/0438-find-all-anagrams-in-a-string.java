class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> list = new ArrayList<>();
        int n = s.length(), pl = p.length();
        if (pl > n) return list;

        int[] pCount = new int[26];
        int[] sCount = new int[26];
        for (int i = 0; i < pl; i++) {
            pCount[p.charAt(i) - 'a']++;
            sCount[s.charAt(i) - 'a']++;
        }

        if (Arrays.equals(pCount, sCount)) list.add(0);

        for (int i = pl; i < n; i++) {
            sCount[s.charAt(i) - 'a']++;
            sCount[s.charAt(i - pl) - 'a']--;
            if (Arrays.equals(pCount, sCount)) list.add(i - pl + 1);
        }

        return list;
    }
}