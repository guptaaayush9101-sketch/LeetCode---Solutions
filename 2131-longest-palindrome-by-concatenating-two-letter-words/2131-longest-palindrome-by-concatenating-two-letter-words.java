class Solution {
    public int longestPalindrome(String[] words) {
        HashMap<String, Integer> map = new HashMap<>();
        int count = 0;
        int n = words.length;
        for (int i = 0; i < n; i++) {
            String rev = new StringBuilder(words[i]).reverse().toString();
            if (map.containsKey(rev)) {
                count += 4;
                map.put(rev, map.get(rev) - 1);
                if (map.get(rev) == 0) {
                    map.remove(rev);
                }
            } else {
                map.put(words[i], map.getOrDefault(words[i], 0) + 1);
            }
        }
        for (String s : map.keySet()) {
            if (s.equals(new StringBuilder(s).reverse().toString())) {
                count += 2;
                break;
            }
        }
        return count;
    }
}