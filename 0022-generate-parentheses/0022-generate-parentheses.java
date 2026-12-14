class Solution {
    List<String> packages = new ArrayList<>();

    public List<String> generateParenthesis(int n) {
        process(n, 0, 0, "");
        return packages;
    }

    public void process(int n, int open, int closed, String cur) {
        // termination
        if (open == n && closed == n) {
            packages.add(cur);
            return;
        }
        // recursion
        if (open < n) {
            process(n, open+1, closed, cur + "(");
        }

        if (open > closed) {
            process(n, open, closed+1, cur + ")");
        }
    }
}