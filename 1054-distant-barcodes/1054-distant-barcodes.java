
class Solution {
    public int[] rearrangeBarcodes(int[] barcodes) {

        // Step 1: Count frequency
        Map<Integer, Integer> mp = new HashMap<>();

        for (int barcode : barcodes) {
            mp.put(barcode, mp.getOrDefault(barcode, 0) + 1);
        }

        // Step 2: Sort entries by frequency (descending)
        List<Integer> list = new ArrayList<>(mp.keySet());

        list.sort((a, b) -> mp.get(b) - mp.get(a));

        // Step 3: Create answer array
        int[] ans = new int[barcodes.length];

        int index = 0;

        // Step 4: Fill even positions first, then odd positions
        for (int barcode : list) {

            int freq = mp.get(barcode);

            while (freq > 0) {

                if (index >= ans.length) {
                    index = 1;
                }

                ans[index] = barcode;

                index += 2;
                freq--;
            }
        }

        return ans;
    }
}
