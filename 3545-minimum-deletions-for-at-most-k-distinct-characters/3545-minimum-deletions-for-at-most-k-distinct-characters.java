class Solution {
    public int minDeletion(String s, int k) {
        int[] frequency = new int[26];
        for (char c : s.toCharArray()) {
            frequency[c - 'a']++;
        }
        Arrays.sort(frequency);
        int deletions = 0;
        for (int i = 0; i < 26 - k; i++) {
            deletions += frequency[i];
        }
        return deletions;
    }
}