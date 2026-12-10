class Solution {
    public boolean isSubsequence(String s, String t) {
        var bigOne = s.length() > t.length() ? s : t;
        
        // 두개의 문자열을 비교한다
        // 하나의 포인터는 왼쪽 끝, 하나는 오른쪽 끝
        // 만약 첫번째 글자가 2번째 문자열에 들어있다면(s or e) 포인터를 오른쪽 또는 왼쪽으로 하나옮기고
        // 없다면 pass
        var sp = 0;
        var ep = 0;

        while (sp < s.length() && ep < t.length()) {
            if (s.charAt(sp) == t.charAt(ep)) {
                sp++;
            }
            ep++;
        }

        return sp == s.length();
    }
}