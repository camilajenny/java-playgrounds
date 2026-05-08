package playground.sliding;

import javax.xml.stream.events.Characters;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.function.*;
import java.util.stream.IntStream;

import static java.lang.Integer.max;
import static java.lang.Integer.min;

public class SlidingWindow {
    public static void main(String[] args) {
//        System.out.println(prefixSums(new int[]{1, -2, 4, 5, -2, 1, -3, 6, 2}, 4));
//        System.out.println(minimumWindowSubstring("atsrtrtrrrtrttssaasssassatatt", "trtssat"));

//        System.out.println(modPrefix(new int[]{1, 2, 4, 5, 2, 1, 3, 6, 2}, 7));
        System.out.println(zerosAndOnes(new int[]{1, 0, 0, 1, 1, 1, 0, 1, 0}));
    }

    static int zerosAndOnes(int[] inventory) {
        int prefix = 0, maxLen = 0;
        var sums = new HashMap<Integer, Integer>();
        sums.put(0, -1);
        for (int i = 0; i < inventory.length; i++) {
            if(inventory[i] == 0)
                inventory[i] = -1;
        }
        for(int right = 0; right < inventory.length; right++) {
            prefix += inventory[right];
            Integer index = sums.get(prefix);
            if(index != null) {
                int len = right - index;
                maxLen = max(len, maxLen);
            }
            sums.putIfAbsent(prefix, right);
        }
        return maxLen;
    }

    static int modPrefix(int[] inventory, int k) {
        int res  = 0, prefix = 0;
        var freq = new HashMap<Integer, Integer>();
        freq.put(0, 1);
        for (int num : inventory) {
            prefix += num;
            int s = ((prefix % k) + k) % k;
            res += freq.getOrDefault(s, 0);
            freq.put(s, freq.getOrDefault(s, 0) + 1);
        }
        return res;
    }

    static String minimumWindowSubstring(String s, String t) {
        char[] ss = s.toCharArray(), tt = t.toCharArray();
        int left = 0, resLeft = 0, resRight = 0, minLen = Integer.MAX_VALUE;
        int satisfied = 0;
        Map<Character, Integer> ssFreq = new HashMap<>(), ttFreq = new HashMap<>();
        Predicate<Integer> contains = (sat) -> ttFreq.size() == sat;
        for (char c : tt)
            ttFreq.put(c, ttFreq.getOrDefault(c, 0) + 1);
        for (int right = 0; right < ss.length; right++) {
            int currentFreq = ssFreq.getOrDefault(ss[right], 0) + 1;
            ssFreq.put(ss[right], currentFreq);
            if (currentFreq == ttFreq.get(ss[right]))
                satisfied += 1;
            while (contains.test(satisfied)) {
                if (right - left + 1 < minLen) {
                    resLeft = left;
                    resRight = right;
                    minLen = right - left + 1;
                }
                currentFreq = Optional.ofNullable(
                        ssFreq.computeIfPresent(ss[left], (c, freq) -> freq == 1 ? null : freq - 1)
                ).orElse(0);
                if(currentFreq == ttFreq.get(ss[left]) - 1)
                    satisfied -= 1;
                left++;
            }
        }

        var sb = new StringBuilder();
        for (int i = resLeft; i <= resRight; i++) {
            sb.append(ss[i]);
        }
        return sb.toString();
    }

    static int prefixSums(int[] inventory, int k) {
        var map = new HashMap<Integer, Integer>();
        map.put(0, -1);
        int prefixSum = 0, maxLen = 0, res = 0;
        for (int right = 0; right < inventory.length; right++) {
            prefixSum += inventory[right];
            map.putIfAbsent(prefixSum, right);
            if (map.containsKey(prefixSum - k)) {
                maxLen = Math.max(maxLen, right - map.get(prefixSum - k));
            }
        }
        return maxLen;
    }

    static int fixedWindow(int[] inventory, int k) {
        int left = 0, right = k - 1;
        int sum = Arrays.stream(inventory).limit(k).sum(), maxSum = sum;
        while (++right < inventory.length) {
            sum = sum - inventory[left++] + inventory[right];
            if (maxSum < sum)
                maxSum = sum;
        }
        return maxSum;
    }

    //<editor-fold desc="sliding window">
    static int solutionChar(final String s, int k) {
        var chars = s.toCharArray();
        Map<Character, Integer> freq = new HashMap<>();
        int left = 0, maxLen = 0;

        for (int right = 0; right < chars.length; right++) {
            freq.put(chars[right], freq.getOrDefault(chars[right], 0) + 1);

            while (freq.size() > k) {
                freq.put(chars[left], freq.get(chars[left]) - 1);
                if (freq.get(chars[left]) == 0)
                    freq.remove(chars[left]);
                left++;
            }

            maxLen = max(maxLen, right - left + 1);
        }

        return maxLen;
    }

    static int solutionInt(final int[] inventory, int k) {
        IntFunction<Integer> countAtMost = limit -> {
            long product = 1;
            int left = 0, res = 0;
            for (int right = 0; right < inventory.length; right++) {
                product *= inventory[right];
                while (product >= limit) {
                    product /= inventory[left];
                    left++;
                }
                res += right - left + 1;
            }
            return res;
        };

        return countAtMost.apply(k);
    }
    //</editor-fold>
}
