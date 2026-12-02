package LeetcodeDaily;

import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;

public class SmallestStringWithSwaps {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        DSU dsu = new DSU(n);
        for (List<Integer> pair : pairs) dsu.union(pair.get(0), pair.get(1));

        int[] root = IntStream.range(0, n).map(dsu::find).toArray();  // root[i]: the root of i's group
        StringBuilder[] letters = new StringBuilder[n];  // letters[root]: the letters of its group
        for (int i = 0; i < n; i++) {
            if (letters[root[i]] == null) letters[root[i]] = new StringBuilder();
            letters[root[i]].append(s.charAt(i));
        }
        for (StringBuilder chars : letters) {
            if (chars == null) continue;
            char[] sorted = chars.toString().toCharArray();
            Arrays.sort(sorted);
            chars.setLength(0);
            chars.append(sorted).reverse();  // the smallest letter ends on top
        }
        StringBuilder result = new StringBuilder(n);
        for (int r : root) {
            StringBuilder chars = letters[r];
            result.append(chars.charAt(chars.length() - 1));
            chars.setLength(chars.length() - 1);
        }
        return result.toString();
    }
}