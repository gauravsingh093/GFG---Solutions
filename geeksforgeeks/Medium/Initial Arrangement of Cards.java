class Solution {
public:
    vector<int> rotation(int n) {
        vector<int> bit(n + 1, 0);
        for (int i = 1; i <= n; i++) {
            for (int j = i; j <= n; j += j & -j) {
                bit[j] += 1;
            }
        }

        int maxPow = 1;
        while ((maxPow << 1) <= n) {
            maxPow <<= 1;
        }

        vector<int> ans(n);
        int pos = 0;

        for (int k = 1; k <= n; k++) {
            int rem = n - k + 1;
            pos = (pos + k) % rem;

            int target = pos + 1;
            int idx = 0;
            for (int step = maxPow; step > 0; step >>= 1) {
                int nextIdx = idx + step;
                if (nextIdx <= n && bit[nextIdx] < target) {
                    target -= bit[nextIdx];
                    idx = nextIdx;
                }
            }
            idx += 1;

            ans[idx - 1] = k;

            for (int j = idx; j <= n; j += j & -j) {
                bit[j] -= 1;
            }
        }

        return ans;
    }
};