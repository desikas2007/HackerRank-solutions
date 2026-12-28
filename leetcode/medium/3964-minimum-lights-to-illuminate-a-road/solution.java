class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);
                diff[left]++;
                diff[right + 1]--;
            }
        }

        int addedBulbs = 0;
        int activeCoverage = 0;
        int i = 0;

        while (i < n) {
            activeCoverage += diff[i];

            if (activeCoverage > 0) {
                i++;
            } else {
                addedBulbs++;
                int installPos = Math.min(n - 1, i + 1);
                int coverEnd = Math.min(n - 1, installPos + 1);

                while (i <= coverEnd) {
                    i++;
                    if (i < n) {
                        activeCoverage += diff[i];
                    }
                }
            }
        }

        return addedBulbs;
    }
}
