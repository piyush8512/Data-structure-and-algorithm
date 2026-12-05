// public class hashinginstring {
    
// }

import java.util.*;

class RollingHash {
    private static final long MOD1 = 1000000007L;
    private static final long MOD2 = 1000000009L;
    private static final long BASE = 911382L;

    private long[] hash1;
    private long[] hash2;
    private long[] power1;
    private long[] power2;

    public RollingHash(String s) {
        int n = s.length();
        hash1 = new long[n + 1];
        hash2 = new long[n + 1];
        power1 = new long[n + 1];
        power2 = new long[n + 1];
        power1[0] = 1;
        power2[0] = 1;

        for (int i = 0; i < n; i++) {
            int value = s.charAt(i);

            hash1[i + 1] = (hash1[i] * BASE + value) % MOD1;
            hash2[i + 1] = (hash2[i] * BASE + value) % MOD2;

            power1[i + 1] = (power1[i] * BASE) % MOD1;
            power2[i + 1] = (power2[i] * BASE) % MOD2;
        }
    }

    /*
       Returns the double hash of substring [left, right).
    */
    public long[] getHash(int left, int right) {
        long x1 =
            hash1[right] - (hash1[left] * power1[right - left]) % MOD1;

        long x2 =
            hash2[right] - (hash2[left] * power2[right - left]) % MOD2;

        // The subtraction can become negative after removing the prefix.
        if (x1 < 0) {
            x1 += MOD1;
        }

        // The second hash needs the same negative-value fix.
        if (x2 < 0) {
            x2 += MOD2;
        }

        return new long[]{x1, x2};
    }
}

class Solution {
    public List<Integer> findPatternOccurrences(String text, String pattern) {
        List<Integer> result = new ArrayList<>();
        if (pattern.isEmpty() || pattern.length() > text.length()) return result;
        RollingHash textHash = new RollingHash(text);
        RollingHash patternHash = new RollingHash(pattern);
        int n = text.length();
        int m = pattern.length();
        long[] targetHash = patternHash.getHash(0, m);

        for (int i = 0; i + m <= n; i++) {
            long[] windowHash = textHash.getHash(i, i + m);
            if (Arrays.equals(windowHash, targetHash)) {
                if (text.startsWith(pattern, i)) {
                    result.add(i);
                }
            }
        }

        return result;
    }

    /*
       Checks whether two half-open substrings are equal.
    */
    public boolean areSubstringsEqual(
        String s, int l1, int r1, int l2, int r2
    ) {
        // Invalid ranges are rejected before hashing.
        if (l1 < 0 || l2 < 0 || r1 > s.length() ||
            r2 > s.length() || l1 > r1 || l2 > r2) {
            return false;
        }

        // Different lengths cannot represent equal substrings.
        if (r1 - l1 != r2 - l2) {
            return false;
        }

        RollingHash rollingHash = new RollingHash(s);
        long[] firstHash = rollingHash.getHash(l1, r1);
        long[] secondHash = rollingHash.getHash(l2, r2);

        // Different hashes prove that the substrings are different.
        if (!Arrays.equals(firstHash, secondHash)) {
            return false;
        }

        return s.substring(l1, r1).equals(s.substring(l2, r2));
    }

    /*
       Finds a duplicate substring start for a fixed length.
    */
    private int duplicateStartForLength(
        String s, int length, RollingHash rollingHash
    ) {
        // Length 0 is always valid but not useful as an answer.
        if (length == 0) {
            return 0;
        }

        Map<String, List<Integer>> seen = new HashMap<>();
        int n = s.length();

        for (int i = 0; i + length <= n; i++) {
            long[] currentHash = rollingHash.getHash(i, i + length);
            String key = currentHash[0] + "#" + currentHash[1];

            // A repeated hash may mean a real duplicate or a rare collision.
            if (seen.containsKey(key)) {
                for (int previous : seen.get(key)) {
                    // Exact comparison confirms the duplicate safely.
                    if (s.regionMatches(previous, s, i, length)) {
                        return i;
                    }
                }
            }

            seen.computeIfAbsent(key, k -> new ArrayList<>()).add(i);
        }

        return -1;
    }

    /*
       Finds any longest substring that appears at least twice.
    */
    public String longestDuplicateSubstring(String s) {
        // A string shorter than 2 cannot have a duplicate substring.
        if (s.length() < 2) {
            return "";
        }

        RollingHash rollingHash = new RollingHash(s);
        int low = 1;
        int high = s.length() - 1;
        int bestStart = -1;
        int bestLength = 0;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            int start = duplicateStartForLength(s, mid, rollingHash);

            // If this length works, try to find an even longer duplicate.
            if (start != -1) {
                bestStart = start;
                bestLength = mid;
                low = mid + 1;
                continue;
            }

            // If this length fails, longer lengths cannot work either.
            high = mid - 1;
        }

        // No duplicate substring was found.
        if (bestStart == -1) {
            return "";
        }

        return s.substring(bestStart, bestStart + bestLength);
    }
}

class Main {
    public static void main(String[] args) {
        Solution sol = new Solution();
        System.out.println(sol.findPatternOccurrences("ababcabcab", "abc"));
        System.out.println(sol.areSubstringsEqual("banana", 1, 4, 3, 6));
        System.out.println(sol.longestDuplicateSubstring("banana"));
    }
}