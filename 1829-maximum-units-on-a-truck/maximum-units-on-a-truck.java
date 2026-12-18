class Solution {
    public int maximumUnits(int[][] boxTypes, int truckSize) {
       Arrays.sort(boxTypes, (a, b) -> Integer.compare(b[1], a[1]));
       int tot = 0;
       for (int i = 0; i < boxTypes.length; i++) {
            if (truckSize > 0 && boxTypes[i][0] <= truckSize) {
                tot += boxTypes[i][0] * boxTypes[i][1];
                truckSize -= boxTypes[i][0];
            }
            else if (truckSize > 0) {
                tot += truckSize * boxTypes[i][1];
                truckSize = 0;
            }
        }

        return tot;
    }
}

   