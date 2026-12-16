class Solution {
    List<String> packages = new ArrayList<>();
    StringBuilder sb = new StringBuilder();
    public List<String> generateParenthesis(int n) {
        // backtracking
        process(0, 0, n);
        return packages;
    }

    public void process(int open, int closed, int n) {
        // termination
        if (open == n && closed == n) {
            packages.add(sb.toString());
            return;
        }
        // backtracking(recursive)
        // deleteCharAt(int index)
        
        // open은 어떤 경우에 추가를 할 수 있을까?
        // n에 도달할때까지(open < n)
        if (open < n) {
            sb.append("(");
            process(open+1, closed, n);
            sb.deleteCharAt(sb.toString().length()-1);
        }

        // closed는 어떤 경우에 추가를 해야할까?
        if (closed < open) {
            sb.append(")");
            process(open, closed+1, n);
            sb.deleteCharAt(sb.toString().length()-1);
        }
    }
}