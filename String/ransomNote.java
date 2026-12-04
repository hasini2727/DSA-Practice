package String;
// Problem: Ransom Note (LeetCode 383)
// Pattern: Frequency Counting
// Time: O(n + m) | Space: O(1)
// Signal: Need to check whether a smaller string can be constructed from the available characters of another string? Count character frequencies and consume them as needed.
class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {

        if(ransomNote.length() > magazine.length()) {
            return false;
        }
        
        int[] freq = new int[26];

        for(int i = 0; i < magazine.length(); i++) {
            freq[magazine.charAt(i) - 'a']++;
        }

        for(int i = 0; i < ransomNote.length(); i++) {

            if(freq[ransomNote.charAt(i) - 'a'] == 0) 
            return false;
                
            else {
                freq[ransomNote.charAt(i) - 'a']--;
            }
        }

        return true;
    }
}