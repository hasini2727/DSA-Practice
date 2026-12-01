
package String;// Problem: Valid Anagram (LeetCode-242)
// Pattern: Character Frequency Counting / Frequency Array
// Time: O(n) | Space: O(1)
// Signal: Need to check whether two strings contain the same characters with the same frequencies? Count each character in one string and subtract its frequency in the other, then verify all counts are zero.
class Solution {
    public boolean isAnagram(String s, String t) {

        if(s.length() != t.length()) {
            return false;
        }

        int[] freq = new int[26];
        for(int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
            freq[t.charAt(i) - 'a']--;
        }

        for(int c: freq) {
            if(c != 0) {
                return false;
            }
        }

        return true;
    }
}
