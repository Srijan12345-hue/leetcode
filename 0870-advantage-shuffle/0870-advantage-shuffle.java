
import java.util.*;

class pair {
    int key;
    int value;

    pair(int ke, int val) {
        this.key = ke;
        this.value = val;
    }
}

class Solution {
    public int[] advantageCount(int[] nums1, int[] nums2) {

        int n = nums2.length;

        Arrays.sort(nums1);

        // Max heap: largest nums2 element first
        PriorityQueue<pair> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(b.key, a.key)
        );

        // Store nums2 elements with their original indices
        for (int i = 0; i < n; i++) {
            pq.offer(new pair(nums2[i], i));
        }

        int[] ans = new int[n];

        int l = 0;
        int r = n - 1;

        while (!pq.isEmpty()) {

            pair p = pq.poll();

            if (nums1[r] > p.key) {

                // We can beat this nums2 element
                ans[p.value] = nums1[r];
                r--;

            } else {

                // Sacrifice the smallest nums1 element
                ans[p.value] = nums1[l];
                l++;
            }
        }

        return ans;
    }
}
