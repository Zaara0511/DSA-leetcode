class Solution {
    public int countTriplets(int[] arr) {
        int[] xorsum = new int[arr.length + 1];
        xorsum[0] = 0;

        for (int i = 1; i <= arr.length; i++) {
            xorsum[i] = arr[i - 1] ^ xorsum[i - 1];
        }

        int c = 0;

        for (int i = 0; i < arr.length; i++) {
            for (int k = i+1; k < arr.length; k++) {
                if (xorsum[i] == xorsum[k+1]) {
                    c += (k - i) ;
                }
            }
        }

        return c;
    }
}