class Solution {
    public int scoreOfParentheses(String s) {

        Stack<Integer> st = new Stack<>();

        int sc = 0;

        for(int i=0;i<s.length();i++)
        {
            char ch = s.charAt(i);

            if(ch=='(')
            {
                st.push(sc);

                sc = 0;
            }

            else
            {
                sc = st.pop()+Math.max(2*sc,1);
            }
        }

        return sc;
        
    }
}