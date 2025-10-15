import java.util.*;

class CharReplacement {

    public static int characterReplacement(String s, int k) {
        HashMap<Character, Integer> map = new HashMap<>();

        int left = 0;
        int maxFreq = 0;
        int res = 0;

        for (int right = 0; right < s.length(); right++) {
            map.put(s.charAt(right), map.getOrDefault(s.charAt(right), 0) + 1);

            maxFreq = Math.max(maxFreq, map.get(s.charAt(right)));

            while ((right - left + 1) - maxFreq > k) {
                char leftChar = s.charAt(left);
                map.put(leftChar, map.get(leftChar) - 1);
                left++;
            }

            res = Math.max(right - left + 1, res);
        }

        return res;
    }

    public static void main(String[] args) {
        String s1 = "AABABBA";
        int k1 = 1;
        System.out.println("Input: " + s1 + ", k=" + k1);
        System.out.println("Output: " + characterReplacement(s1, k1));

        String s2 = "ABAB";
        int k2 = 2;
        System.out.println("Input: " + s2 + ", k=" + k2);
        System.out.println("Output: " + characterReplacement(s2, k2));
    }
}
