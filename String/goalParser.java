package String;
// Problem: Goal Parser Interpretation (LeetCode 1678)
// Pattern: String Traversal / Simulation
// Time: O(n) | Space: O(n)
// Signal: Need to interpret or transform a string based on predefined patterns? Traverse the string and build the output by matching each pattern.
class Solution {
    public String interpret(String command) {

        String ans = "";

        for(int i = 0; i < command.length(); i++) {
            if(command.charAt(i) == 'G') {
                ans += "G";
            }

            else if(command.charAt(i++) == '(') {
                if(command.charAt(i) == ')') {
                    ans += "o";
                }
                else{
                    ans += "al";
                    i += 2;
                }
            }
        }
        
        return ans;
    }
}