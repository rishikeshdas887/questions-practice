<h2><a href="https://www.naukri.com/code360/problems/reverse-dll-nodes-in-groups_920399" target="_blank" rel="noopener noreferrer">Reverse DLL nodes in groups </a></h2>

| | |
|---|---|
| **Difficulty** | Medium |
| **Language** | Java |
| **Verdict** | Accepted |
| **Problem Link** | [Code360](https://www.naukri.com/code360/problems/reverse-dll-nodes-in-groups_920399) |

## Topics
_No topics available_

---

## Problem Statement

<h4 id="you-are-given-a-doubly-linked-list-of-integers-and-a-positive-integer-k-representing-the-group-size-modify-the-linked-list-by-reversing-every-group-of-k-nodes-in-the-linked-list">You are given a Doubly Linked List of integers and a positive integer &#39;K&#39; representing the group size. Modify the linked list by reversing every group of &#39;K&#39; nodes in the linked list.</h4>

<pre><code>A doubly linked list is a type of linked list that is bidirectional, that is, it can be traversed in both directions, forward and backward. 
</code></pre>

<h6 id="note">Note:</h6>

<pre><code>If the number of nodes in the list or in the last group is less than K, just reverse the remaining nodes. 
</code></pre>

<h5 id="example">Example:</h5>

<pre><code>Linked list: 8 9 10 11 12
K: 3 

Output: 10 9 8 12 11

We reverse the first K (3) nodes. Now, since the number of nodes remaining in the list (2) is less than K, we just reverse the remaining nodes (11 and 12).  
</code></pre>

<h5 id="input-format">Input Format</h5>

<pre><code>The first line of input contains an integer T, the number of test cases.

The first line of every test case contains the elements of the singly linked list separated by a single space and terminated by -1. Hence, -1 would never be a list element.

The second line of every test case contains the positive integer ‘K’.
</code></pre>

<h5 id="output-format">Output Format:</h5>

<pre><code>For every test case, print the modified linked list. The elements of the modified list should be single-space separated, terminated by -1.
</code></pre>

<h5 id="note">Note:</h5>

<pre><code>You do not need to print anything, it has already been taken care of. Just implement the given function.
</code></pre>

<h5 id="constraints">Constraints:</h5>

<pre><code>1 &lt;= T &lt;= 10    
1 &lt;= N &lt;= 5 * 10^4
1 &lt;= K &lt;=  10^5
-10^3 &lt;= data &lt;= 10^3 and data != -1

Time Limit: 1 sec
</code></pre>


<h5 id="sample-input-1">Sample Input 1:</h5>

<pre><code>1 
1 2 3 4 5 6 7 -1
2  
</code></pre>

<h5 id="sample-output-1">Sample Output 1:</h5>

<pre><code>2 1 4 3 6 5 7 -1
</code></pre>

<h5 id="explanation-of-sample-input-1">Explanation of sample input 1:</h5>

<pre><code>In the given linked list, we have to reverse the first two nodes, then reverse the next two nodes, and so on… until all the nodes are processed in the same way.
The modified linked list after the above process is 2 1 4 3 6 5 7 -1
</code></pre>

<h5 id="sample-input-2">Sample Input 2:</h5>

<pre><code>2
5 10 -6 4 7 -1 
3 
10 20 30 40 50 -1
1 
</code></pre>

<h5 id="sample-output-2">Sample Output 2:</h5>

<pre><code>-6 10 5 7 4 -1
10 20 30 40 50 -1
</code></pre>
