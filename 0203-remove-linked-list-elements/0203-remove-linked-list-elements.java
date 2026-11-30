/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode removeElements(ListNode head, int val) {

        // step 1 -> catch the value using while loop
        // step 2 ->connect the previous node with the node that is after the to be deleted node 
      ListNode dummy =new ListNode(0);   //dumy nodes when modification /deletion of head is given in the question
      dummy.next=head;     
     
     ListNode curr=dummy; //start traversal from dummy 
     while(curr.next!=null){
       if(curr.next.val==val){
        curr.next=curr.next.next;
       }else{
        curr=curr.next;
       }
     }

       
        return dummy.next;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna