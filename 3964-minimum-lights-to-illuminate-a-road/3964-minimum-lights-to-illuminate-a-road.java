
class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        // Mark ranges illuminated by existing bulbs
        for (int i = 0; i < n; i++) {
            int v = lights[i];

            if (v > 0) {
                int left = Math.max(0, i - v);
                int right = Math.min(n - 1, i + v);

                diff[left]++;
                diff[right + 1]--;
            }
        }

        int ans = 0;
        int sum = 0;
        int dark = 0;

        // Count consecutive unilluminated positions
        for (int i = 0; i < n; i++) {
            sum += diff[i];

            if (sum == 0) {
                dark++;
            } else {
                ans += (dark + 2) / 3;
                dark = 0;
            }
        }

        // Handle remaining dark positions
        ans += (dark + 2) / 3;

        return ans;
    }
}