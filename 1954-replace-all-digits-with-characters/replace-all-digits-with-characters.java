class Solution {
    public String replaceDigits(String s) {
        int n = s.length();
        StringBuilder sb = new StringBuilder();

        for(int i=0; i<n; i++){
            char ch = s.charAt(i);

            if(Character.isLetter(ch)){
                sb.append(ch);
            }
            if(Character.isDigit(ch)){
                char cx = (char) (s.charAt(i - 1) + (ch - '0'));
                sb.append(cx);
            }
        }

        return sb.toString();
    }
}