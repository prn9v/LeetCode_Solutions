class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder(s);

        for(int i = 1; i < s.length(); i+=2) {
            char ch = shift(s.charAt(i-1),s.charAt(i));
            System.out.println(ch);
            sb.setCharAt(i,ch);
        }

        return sb.toString();
    }

    private char shift(char a, char num) {
        int n = num - '0';
        int start = a - 'a';
        int itr = start + n;
        return (char)('a' + itr);
    }
}