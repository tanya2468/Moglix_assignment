public class LongValidParentheses {
    public static int longValidParentheses(String s) {
        if (s == null || s.length() < 2) {
            return 0;
        }

        java.util.Stack<Integer> st = new java.util.Stack<>();
        st.push(-1);
        int max = 0;

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(') {
                st.push(i);
            } else {
                st.pop();
                if (st.isEmpty()) {
                    st.push(i);
                } else {
                    max = Math.max(max, i - st.peek());
                }
            }
        }

        return max;
    }

    public static void main(String[] args) {
        System.out.println(longValidParentheses("(()"));      // Output: 2
        System.out.println(longValidParentheses(")()())"));   // Output: 4
        System.out.println(longValidParentheses(""));         // Output: 0
    }
}
