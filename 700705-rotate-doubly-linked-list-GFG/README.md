# [Rotate Doubly Linked List](https://www.geeksforgeeks.org/problems/rotate-doubly-linked-list-by-p-nodes/1)
## Easy
Given a doubly linked list, rotate the linked list counter-clockwise by k nodes. Here k is a given positive integer and its value is smaller or equal than the size of linked list.
Examples : 
Input: head = [1, 2, 3, 4, 5, 6] k = 2
Output: 3 &lt;-&gt; 4 &lt;-&gt; 5 &lt;-&gt; 6 &lt;-&gt; 1 &lt;-&gt; 2
Explanation: Doubly linked list after rotating
2 nodes is: 3 4 5 6 1 2.
Input: head = [3, 4, 5, 1], k = 3
Output: 1 &lt;-&gt; 3 &lt;-&gt; 4 &lt;-&gt; 5
Input: head = [1, 2, 3], k = 2
Output: 3 &lt;-&gt; 1 &lt;-&gt; 2