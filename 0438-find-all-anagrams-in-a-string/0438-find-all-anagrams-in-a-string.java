class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> list = new ArrayList<>();
        int start = 0;
        int end = 0;
        int n = s.length();
        HashMap<Character, Integer> map = new HashMap<>();
        for (char c : p.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }
        int pl = p.length();
        int count = map.size();
        while (end < n) {
            char c = s.charAt(end);
            if (map.containsKey(c)) {
                map.put(c, map.get(c) - 1);
                if (map.get(c) == 0) {
                    count--;
                }
            }

            if (end - start + 1 < pl) {
                end++;
            } else {
                if (count == 0) {
                    list.add(start);
                }
                char x = s.charAt(start);
                if (map.containsKey(x)) {
                    if (map.get(x) == 0) {
                        count++;
                    }
                    map.put(x, map.get(x) + 1);
                }
                start++;
                end++;
            }
        }
        return list;
    }
}