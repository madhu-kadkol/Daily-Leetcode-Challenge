class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        if (n > m) {
            return false;
        }
        int[] pref = new int[n + 1];
        pref[0] = -1;
        int tIdx = 0;
        for (int i = 0; i < n; i++) {
            while (tIdx < m && t.charAt(tIdx) != s.charAt(i)) {
                tIdx++;
            }
            if (tIdx < m) {
                pref[i + 1] = tIdx;
                tIdx++;
            } else {
                pref[i + 1] = m;
            }
        }
        if (pref[n] < m) {
            return true;
        }
        int[] suff = new int[n + 1];
        suff[n] = m;
        tIdx = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            while (tIdx >= 0 && t.charAt(tIdx) != s.charAt(i)) {
                tIdx--;
            }
            if (tIdx >= 0) {
                suff[i] = tIdx;
                tIdx--;
            } else {
                suff[i] = -1;
            }
        }
        for (int i = 0; i < n; i++) {
            if (pref[i] < m && suff[i + 1] >= 0 && pref[i] + 1 < suff[i + 1]) {
                return true;
            }
        }
        return false;
    }
}