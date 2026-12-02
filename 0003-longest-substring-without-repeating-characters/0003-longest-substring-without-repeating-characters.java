class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n = s.length();
        int max = 0;
        for(int i = 0; i < n; i++){
            HashSet<Character> set = new HashSet<>();
            for(int j = i; j < n; j++){
                char idx = s.charAt(j);
                if(set.contains(idx)) break;
                set.add(idx);
                max = Math.max(max, j - i + 1);
            }
        }  return max;
    }
}