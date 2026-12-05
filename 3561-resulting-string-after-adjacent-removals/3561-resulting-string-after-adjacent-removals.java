
class Solution {
    public String resultingString(String s) {
        StringBuilder st = new StringBuilder();

        for (char c : s.toCharArray()) {

            if (st.length() > 0) {
                char top = st.charAt(st.length() - 1);

                int diff = Math.abs(c - top);

                // Check consecutive characters,
                // including circular adjacency (a and z)
                if (diff == 1 || diff == 25) {
                    st.deleteCharAt(st.length() - 1);
                    continue;
                }
            }

            st.append(c);
        }

        return st.toString();
    }
}