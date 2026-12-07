public class Solution {
    public int minimumBuckets(String street) {
        char[] arr = street.toCharArray();
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == '.') {
                continue;
            }
            if (i + 1 < arr.length && arr[i + 1] == '.') {
                continue;
            }
            if (i - 1 >= 0 && arr[i - 1] == '.') {
                continue;
            }
            return -1;
        }
        int x = 0;
        for (int j = 0; j < arr.length; j++) {
            if (arr[j] == 'H') {
                if (j - 1 >= 0 && arr[j - 1] == 'X') {
                    continue;
                }
                if (j + 1 < arr.length && arr[j + 1] == '.') {
                    arr[j + 1] = 'X';
                } else {
                    arr[j - 1] = 'X';
                }
                x++;
            }
        }
        return x;
    }
}
