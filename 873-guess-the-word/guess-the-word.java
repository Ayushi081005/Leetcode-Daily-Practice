/**
 * // This is the Master's API interface.
 * // You should not implement it, or speculate about its implementation
 * interface Master {
 *     public int guess(String word) {}
 * }
 */
class Solution {
    public void findSecretWord(String[] words, Master master) {
        List<String> candidates = new ArrayList<>(Arrays.asList(words));

        while (!candidates.isEmpty()) {
            String bestGuess = pickBestWord(candidates);
            int matches = master.guess(bestGuess);

            if (matches == 6) {
                return;
            }

            List<String> nextCandidates = new ArrayList<>();
            for (String word : candidates) {
                if (countMatches(word, bestGuess) == matches) {
                    nextCandidates.add(word);
                }
            }
            candidates = nextCandidates;
        }
    }

    private String pickBestWord(List<String> candidates) {
        String bestWord = candidates.get(0);
        int minWorstCase = Integer.MAX_VALUE;

        for (String w1 : candidates) {
            int[] buckets = new int[7];
            for (String w2 : candidates) {
                buckets[countMatches(w1, w2)]++;
            }

            int worstCase = 0;
            for (int count : buckets) {
                worstCase = Math.max(worstCase, count);
            }

            if (worstCase < minWorstCase) {
                minWorstCase = worstCase;
                bestWord = w1;
            }
        }
        return bestWord;
    }

    private int countMatches(String a, String b) {
        int matches = 0;
        for (int i = 0; i < 6; i++) {
            if (a.charAt(i) == b.charAt(i)) {
                matches++;
            }
        }
        return matches;
    }
}