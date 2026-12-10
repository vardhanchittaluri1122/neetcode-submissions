
class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashMap<Character, Integer> map = new HashMap<>();

        int l = 0, max = 0, start = 0;

        for (int r = 0; r < s.length(); r++) {
            char ch = s.charAt(r);

            if (map.containsKey(ch) && map.get(ch) >= l) {
                l = map.get(ch) + 1;
            }

            map.put(ch, r);

            if (r - l + 1 > max) {
                max = r - l + 1;
                start = l;
            }
        }

        System.out.println(s.substring(start, start + max));

        return max;
    }
}