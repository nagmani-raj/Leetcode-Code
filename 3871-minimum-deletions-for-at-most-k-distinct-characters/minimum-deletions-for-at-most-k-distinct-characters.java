public class Solution {
    public int minDeletion(String s, int k) {
        int n = s.length();
        int count = 0;
        int[] carr = new int[26];
        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);
            carr[ch - 'a']++;
        }
        int dischar = 0;
        for (int i = 0; i < 26; i++) {
            if (carr[i] > 0) {
                dischar++;
            }
        }
        while (dischar > k) {
            int minF = Integer.MAX_VALUE;
            int idx = -1;
            for (int i = 0; i < 26; i++) {
                if ((carr[i] > 0) && minF > carr[i]) {
                    minF = carr[i];
                    idx = i;
                }
            }
            count += minF;
            carr[idx] = 0;
            dischar--;
        }
        return count;
    }
}