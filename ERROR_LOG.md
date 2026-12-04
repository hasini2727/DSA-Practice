# DSA Error Log
   Tracking bugs, logic slip-ups, and key takeaways here.

## Date: May 19, 2026
**Problem:** Two Sum

**Why I got stuck:** 
- Brain defaulted to nested loop
- Mixed up Keys and Values

**What I learned:** 
- Key = Data to find instantly (complement number: target - currentNum).
- Value = Data to retrieve (the index of that old number).
- Hash Map lets you look backward in O(1) 

**Pattern Missed:** Hash Map Lookback / Complement Search


## Date: May 20, 2026

**Problem:** Factorial of Number

**Why I got stuck:**
- Tracking recursive calls and returns.
- Understanding how values move through the call stack.

**What I learned:**
Base Case: n <= 1 stops recursion safely.
Recursive Step: Solve using n * fact(n - 1).
Recursive calls use stack memory for each function call.

**Pattern Used:** Direct Recursion


## Date: May 22, 2026

**Problem:** Binary Search

**Why I got stuck:**
- mid was not updating inside loop.
- Confused about return types and scope.

**What I learned:**
- Recalculate mid inside while.
- void methods cannot return values.

**Pattern Used:** Binary Search


## Date: May 24, 2026

**Problem:** Move Zeroes

**Why I got stuck:**
- Initially focused on moving zeros instead of placing non-zeros.
- Confused about swap vs direct placement logic.

**What I learned:**
- Use a write pointer to place non-zero elements in order.
- Remaining positions automatically become zero.

**Pattern Used:** Two Pointers (Stable Partition / In-place rearrangement)


## Date: May 25, 2026

**Problem:** Find Maximum of Three Numbers

**Why I got stuck:**
- Converted output directly to long, which removed decimal values.
- Assumed inputs would always be integers.

**What I learned:**
- Hidden test cases often include equal numbers and decimal values.
- Math.max() makes comparison logic cleaner and safer.

**Pattern Used:** Input Datatype Handling


## Date: May 26, 2026

**Problem:** Frequency Count of Array Elements

**Why I got stuck:**
- Repeatedly updated the HashMap without increasing the counter.
- Used nested loops even after introducing a HashMap.

**What I learned:**
- HashMap can update frequencies in a single traversal.
- containsKey() and get() help track existing counts efficiently.

**Pattern Used:** HashMap


## Date: May 30, 2026

**Problem:** Maximum Element in Array

**Why I got stuck:**
- Tried to return the answer directly from main() using int main(), not realizing Java require public static void main(String[] args).
- Initialized max with 0, which fails for arrays containing only negative numbers.
- Stored the entire array first and then used a second traversal before realizing the maximum can be tracked while reading input.

**What I learned:**
- main() is the program entry point and should print results or call methods that return values.
- When finding a maximum, initialize with the first element (or Integer.MIN_VALUE) to handle all valid inputs.

**Pattern Used:** Single-Pass Array Traversal


## Date: May 30, 2026

**Problem:** Second Largest Element in Array

**Why I got stuck:**

- First used sorting (O(n²)) instead of single pass.
- Missed the rule, when a new max appears, old max must become second max.

**What I learned:**

- Scanner.nextInt() works with spaces and newlines (whitespace separator).
- Each input number should be treated independently during comparison — no need to modify or rewrite stored values like nums[i].

**Pattern Used:** Single-Pass Tracking


## Date: June 7, 2026

**Problem:** Left Rotate Array

**Why I got stuck:**

- Focused on calculating positions while reading input.
- Assumed "memory smaller than input" means O(1) space.
- Did not understand the difference between input space and extra space.
- Struggled to understand how array rotation can be done without another array.

**What I learned:**

- Use k % n to handle large rotation counts.
- O(1) space means memory does not grow with input size.
- An array of size k is not O(1) if k can grow.
- Input size and extra space are measured separately.

**Pattern Used:** Array Rotation using Reversal Technique


## Date: June 11, 2026

**Problem:** Remove Duplicates from Array

**Why I got stuck:**
- Stored unique elements at index i, causing gaps after duplicates were skipped.
- Searched beyond the region containing accepted unique elements.
- Focused on passing sample tests and missed the significance of the constraint N <= 100000.

**What I learned:**
- Input index and result index can represent different things.
- Constraints are clues; N <= 100000 usually means an O(n²) approach may be too slow.
- A logically correct solution can still be rejected due to poor time complexity.

**Pattern Used:** Duplicate Detection(Brute Force Array Approach)


## Date: July 17, 2026

**Problem:** Detect Capital

**Why I got stuck:**
- Used `==` to compare Strings instead of comparing their contents.
- Created extra uppercase and lowercase copies of the entire word, increasing memory usage.
- Didn't realize the problem could be solved by simply counting uppercase letters while traversing once.

**What I learned:**
- `==` checks whether two String references point to the same object, not whether their contents are equal.
- Sometimes counting a simple property (like uppercase letters) is enough to validate all required cases.

**Pattern Used:** String Traversal / Character Counting


## Date: July 18, 2026

**Problem:** Jewels and Stones

**Why I got stuck:**
- Compared every jewel with every stone, causing repeated work.
- Tried using `contains()`, but didn't realize it still searches through the string each time.
- Didn't think about preparing information before processing the stones.

**What I learned:**
- Sometimes it's faster to preprocess the input before solving the main problem.
- A lookup table stores information in advance so answers can be found quickly without searching again.
- A character can be used directly as an array index because Java automatically converts it to its numeric value.

**Pattern Used:** Lookup Table / Character Marking


## Date: July 22, 2026

**Problem:** Length of Last Word

**Why I got stuck:**
- Used trim(), which processes the entire string before solving the actual problem.
- Focused on finding the start and end positions of the last word, then calculating the distance using index arithmetic.
- Made the return expression more complicated than necessary, increasing the chance of off-by-one errors.

**What I learned:**
- When the answer is near the end of the input, start scanning from the end instead of preprocessing the whole string.
- Counting characters while traversing is often simpler and less error-prone than storing positions and calculating the answer later.
- Skipping irrelevant characters (trailing spaces) first lets you process only the part of the string you actually need.

**Pattern Used:** Reverse Traversal (Backward Scanning)


## Date: August 12, 2026

**Problem:** Find the Difference — LeetCode 389

**Why I got stuck:**

- Initially used contains() and only checked whether a character existed, not how many times it appeared.
- Used two frequency arrays and then made another pass to find the extra character.
- Didn't realize that both strings could be handled using one frequency array by tracking the difference in counts.

**What I learned:**

- Matching characters can cancel each other when their counts are increased and decreased.
- A single frequency array can store the difference between two strings.

**Pattern Used:** Frequency Counting / Character Frequency Table


## Date: August 16, 2026

**Problem:** Build Array from Permutation — LeetCode 1920

**Why I got stuck:**

- Initially didn't understand what a permutation meant.
- Got confused about how nums[i] could be used as an index.
- Confused between the index where the answer is stored and the index used to access nums.

**What I learned:**

- nums[i] gives the next index to look at.
- nums[nums[i]] means: use nums[i] as an index and get the value there.
- Direct indexing allows the array to be processed in a single pass.

**Pattern Used:** Array Index Mapping / Direct Indexing


## Date: August 16, 2026

**Problem:** Number of Good Pairs — LeetCode 1512

**Why I got stuck:**

- Initially used nested loops and compared every pair.
- Got confused when the third occurrence of a number added 2 to the count, but then realized it creates 2 new pairs.

**What I learned:**

- Keep track of the previous occurrences of each number.
- The current frequency tells how many new pairs the current number creates.
- Add the frequency to the pair count, then increase the frequency.

**Pattern Used:** Frequency Counting / Incremental Counting


## Date: August 16, 2026

**Problem:** Kids With the Greatest Number of Candies — LeetCode 1431

**Why I got stuck:**

- Got an error because I tried to return boolean[] when the method expected List<Boolean>.
- Didn't know what Boolean meant or why Boolean[] was used.
- Didn't understand what Arrays.asList(ans) did or why it worked with Boolean[] but not boolean[].

**What I learned:**

- Find the maximum value first when every element needs to be compared against it.
- Traverse the array again and check whether each value can reach the maximum after adding extraCandies.
- Boolean[] can be converted to List<Boolean> using Arrays.asList().

**Pattern Used:** Find Maximum + Array Traversal


## Date: August 25, 2026

**Problem:** Richest Customer Wealth — LeetCode 1672

**Pattern Used:** 2D Array Traversal


# Date: August 26, 2026

**Problem:** How Many Numbers Are Smaller Than the Current Number — LeetCode 1365

**Why I got stuck:**

- Initially used nested loops and compared every element with every other element.
- Later optimized by comparing each pair only once, but still had too many comparisons.
- Didn't initially recognize that the values have a small bounded range.

**What I learned:**

- Frequency counting can replace repeated pairwise comparisons when the value range is small.
- Prefix sums can transform frequencies into the number of elements less than or equal to each value.
- The original array must be traversed separately to place each result at its correct index.

**Pattern Used:** Frequency Count + Prefix Sum


# Date: August 28, 2026

**Problem:** Create Target Array in the Given Order — LeetCode 1389

**Why I got stuck:**

- Tried to solve the problem using a frequency array.
- Focused on counting repeated indices instead of handling insertion.
- Struggled to implement the shifting correctly.

**What I learned:**

- Insertion requires making space by shifting elements to the right.
- The current target array itself can handle repeated indices.

**Pattern Used:** Array Insertion + Right Shifting


# Date: August 29, 2026

**Problem:** Truncate Sentence — LeetCode 1816

**Why I got stuck:**

- Initially used two counters: one for characters and one for spaces.
- Didn't realize the loop index 'i' itself gives the position of the required space.
- Was unsure whether substring(0, i) would include or exclude the character at i.

**What I learned:**

- The loop index can directly represent the position of the kth space.
- substring(0, i) excludes index i, so the space is not included.
- If the kth space is not found, the entire sentence should be returned.

**Pattern Used:** String Traversal / Linear Scan


# Date: September 14, 2026

**Problem:** Plus Minus — HackerRank

**Why I got stuck:**

- I was confused about how to convert counts(plus, minus, zero, and n) into decimal ratios.
- I was not clear about why (double) was written before plus, minus, and zero.
- I was also unfamiliar with the printf("%.6f\n", value) format.

**What I learned:**

- Keep counting variables as int, and convert them to double only when calculating the ratio.
- (double)plus / n makes the division decimal instead of integer division.
- %.6f in printf() prints a floating-point value with exactly 6 digits after the decimal point.

**Pattern Used:** Array Traversal / Counting


# Date: September 19, 2026

**Problem:** Subarray Division (Birthday) — HackerRank

**Why I got stuck:**

- Initially recalculated the sum of every subarray from scratch.
- Didn't realize that consecutive windows share most of their elements.
- Was confused about how to handle the first window separately.

**What I learned:**

- A fixed-size window can be moved one position at a time.
- When the window moves, one element leaves and one new element enters.
- Keeping the current sum avoids unnecessary repeated additions.

**Pattern Used:** Sliding Window


# Date: October 2, 2026

**Problem:** Circular Array Rotation — HackerRank

**Why I got stuck:**

- Initially thought HackerRank expected me to actually rotate the entire array because the function returned a List<Integer>.
- When I switched to processing only the queries, I struggled with negative indices and the circular wrapping logic.
- Initially used an if-else based on whether the query index was smaller than k but it failed for some cases.

**What I learned:**

- A right rotation can be viewed as finding the original position of each queried index instead of physically moving the elements.
- Circular positions can be represented using modulo so that indices wrap back to the beginning.
- Using modulo reduces unnecessary rotations and maps each query index back to its original array position.

**Pattern Used:** Array Index Mapping / Modular Arithmetic (Circular Indexing)


# Date: October 3, 2026

**Problem:** sequence Equation — HackerRank

**Why I got stuck:**

- Initially used nested loops to repeatedly search for the required values.
- Didn't notice that the same position information was being searched again and again.
- Didn't realize that I could store the position of each value separately.

**What I learned:**

- A permutation contains each value exactly once, so every value has one unique position.
- An auxiliary array can store the position of each value for quick access.
- For p(p(x)), the position of p(x) can be used to find the final answer directly.

**Pattern Used:** Permutation + Inverse Mapping / Position Mapping


# Date: October 4, 2026

**Problem:** Picking Numbers — HackerRank

**Why I got stuck:**

- Initially misunderstood the condition and thought only adjacent elements needed to have a difference of at most 1.
- Thought 1, 2, 2, 3 would be a valid group because each neighboring pair differs by at most 1.
- Got confused when the input was not sorted and considered sorting before understanding the actual condition.

**What I learned:**

- Any two elements means the smallest and largest elements in the chosen group must differ by at most 1.
- A valid group can contain only one value or two consecutive values such as x and x+1.
- A frequency array can count occurrences and find the largest valid group without sorting.

**Pattern Used:** Frequency Array / Counting


# Date: October 12, 2026

**Problem:** Valid Palindrome — LeetCode 125

**Why I got stuck:**

- Initially used a string of special characters and indexOf() to identify characters to skip.
- Got confused about updating the character variables after moving the pointers.
- Wasn't aware of the Character.isLetterOrDigit() method.

**What I learned:**

- Using i < j in the inner loops prevents the pointers from crossing while skipping invalid characters.
- Using Character.isLetterOrDigit() makes the solution simpler than manually checking ASCII ranges.
- A cleaner implementation can achieve the same time and space complexity as a longer solution.

**Pattern Used:** Two Pointers


# Date: October 13, 2026

**Problem:** Squares of a Sorted Array — LeetCode 977

**Why I got stuck:**

- Initially focused on squaring every element and sorting the entire array.
- Didn't realize the original sorted order could help avoid a separate sorting step.

**What I learned:**

- The element with the largest absolute value must be at one of the two ends of a sorted array.
- Comparing both ends helps identify the largest remaining square.
- Filling the result array from the end keeps the squared values in ascending order.

**Pattern Used:** Two Pointers


## Date: November 8, 2026

**Problem:** Find Numbers with Even Number of Digits — LeetCode 1295

**Pattern Used:** Array Traversal + Conditional Counting


## Date: November 9, 2026
**Problem:** Check If Two String Arrays are Equivalent — LeetCode 1662

**Why I got stuck:**

- Got confused about handling string boundaries while comparing characters.
- Used additional counters to track total characters and validate the result.

**What I learned:**

- Checking whether both arrays are completely traversed is sufficient to validate the final result.
- Calculating the total character counts beforehand is unnecessary.

**Pattern Used:** Two Pointers (String Traversal)


# Date: November 30, 2026

**Problem:** Goal Parser Interpretation — LeetCode 1678

**Why I got stuck:**

- Explored alternative approaches, including using replace(), and compared their performance.
- After getting the solution accepted, questioned whether repeated string concatenation made my approach inefficient.

**What I learned:**

- Java strings are immutable, so repeated concatenation may involve copying the accumulated result.
- StringBuilder can build a string efficiently by appending characters or strings.
- A shorter solution using replace() can also work, but shorter code does not always mean better performance.

**Pattern Used:** String Traversal / Simulation


# Date: November 30, 2026

**Problem:** Pivot Index — LeetCode 724

**Why I got stuck:**

- Initially used a prefix sum array to store cumulative sums.
- Had errors in updating the left and right sums.
- Didn't understand how to avoid storing cumulative sums while still finding the left and right sums.

**What I learned:**

- Calculate the total sum first, then update the right sum by subtracting the current element.
- Maintain the left sum as I move through the array and check whether left sum equals right sum.
- Avoid storing cumulative sums when the required information can be maintained using variables.

**Pattern Used:** Prefix Sum / Running Sum


# Date: December 1, 2026

**Problem:** Valid Anagram — LeetCode 242

**Why I got stuck:**

- Initially used a boolean array, which only marked whether a character existed and didn't track its frequency.
- Updated to an integer array but checked only characters in t, which could miss nonzero frequencies at other positions.
- Tried maintaining a separate count to avoid the second loop, but my logic only toggled array values instead of tracking actual frequency differences.

**What I learned:**

- Character frequency can be tracked using ASCII values or character indexing.
- Incrementing for characters in s and decrementing for characters in t helps compare their frequencies.
- Checking all 26 array positions ensures every character frequency difference is zero.

**Pattern Used:** Character Frequency Counting / Frequency Array


# Date: December 4, 2026

**Problem:** Ransom Note — LeetCode 383

**Pattern Used:** Frequency Counting