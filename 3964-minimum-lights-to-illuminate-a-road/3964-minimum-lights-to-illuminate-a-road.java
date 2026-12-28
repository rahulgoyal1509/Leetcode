class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] prefixSum = new int[n + 1];

        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int l = Math.max(0, i - lights[i]);
                int r = Math.min(n - 1, i + lights[i]);

                prefixSum[l]++;
                prefixSum[r + 1]--;
            }
        }

        int bulbs = 0;
        int active = 0;
        int extraRight = -1;

        for (int i = 0; i < n; i++) {
            active += prefixSum[i];

            if (active > 0 || i <= extraRight) continue;

            bulbs++;
            extraRight = Math.min(n - 1, i + 2);
        }

        return bulbs;
    }
}