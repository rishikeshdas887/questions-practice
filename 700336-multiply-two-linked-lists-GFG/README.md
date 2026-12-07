# [Multiply Two Linked Lists](https://www.geeksforgeeks.org/problems/multiply-two-linked-lists/1)
## Hard
Given the heads of two singly linked lists L1 and L2, where each node stores a single digit of a non-negative integer, return the product of the two numbers represented by the linked lists. Since the answer can be very large, return it modulo 10^9 + 7.
Note: The digits are stored in the same order as the number (most significant digit first).
Examples :
Input: L1 = 3 -&gt; 2 , L2 = 2
Output: 64
Explanation: Multiplication of 32 and 2 gives 64.

Input: L1 = 1 -&gt; 0 -&gt; 0, L2 = 1 -&gt; 0
Output: 1000
Explanation: Multiplication of 100 and 10 gives 1000.
Constraints:1 ≤ number of nodes ≤ 10^50 ≤ node-&gt;data ≤ 9