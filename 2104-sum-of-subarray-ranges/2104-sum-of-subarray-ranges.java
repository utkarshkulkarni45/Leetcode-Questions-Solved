
class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;

        long sumMax = 0;
        long sumMin = 0;

        Stack<Integer> st = new Stack<>();

        // Calculate contribution as maximum
        for (int i = 0; i <= n; i++) {
            while (!st.isEmpty() &&
                   (i == n || nums[st.peek()] < nums[i])) {

                int mid = st.pop();

                int left = st.isEmpty() ? -1 : st.peek();
                int right = i;

                long count = (long)(mid - left) * (right - mid);

                sumMax += count * nums[mid];
            }

            st.push(i);
        }

        st.clear();

        // Calculate contribution as minimum
        for (int i = 0; i <= n; i++) {
            while (!st.isEmpty() &&
                   (i == n || nums[st.peek()] > nums[i])) {

                int mid = st.pop();

                int left = st.isEmpty() ? -1 : st.peek();
                int right = i;

                long count = (long)(mid - left) * (right - mid);

                sumMin += count * nums[mid];
            }

            st.push(i);
        }

        return sumMax - sumMin;
    }
}
