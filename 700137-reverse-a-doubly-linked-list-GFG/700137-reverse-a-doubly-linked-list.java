/* Structure of Doubly Linked List Node
class Node {
    int data;
    Node next;
    Node prev;

    Node(int data) {
        this.data = data;
        this.next = null;
        this.prev = null;
    }
}
*/
class Solution {
    public Node reverse(Node head) {
        // code here
       Node curr = head;
      Node newHead=head;
      Node temp=null;
      while(curr!=null){
          temp=curr.prev;
          curr.prev=curr.next;
          curr.next=temp;
          
          newHead=curr;
          curr =curr.prev;
          
      }
      return newHead;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna