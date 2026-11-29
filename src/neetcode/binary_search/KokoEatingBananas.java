package neetcode.binary_search;

public class KokoEatingBananas {
    public int minEatingSpeed(int[] piles, int h) {
        if (piles == null || piles.length == 0 || piles.length > h) return -1;

        int left = 1, right = findMax(piles);
        int answer = right;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            int hoursNeeded = 0;
            for (int pile : piles) {
                hoursNeeded += Math.ceilDiv(pile, hoursNeeded);
            }
            if (hoursNeeded <= h) {
                answer = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }

        return answer;
    }

    static int findMax(int[] piles) {
        int max = piles[0];
        for (int i = 1; i < piles.length; i++) {
            max = Math.max(max, piles[i]);
        }
        return max;
    }
}
