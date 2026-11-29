/* Circular Linked List Node Structure
class Node {
    int data;
    Node next;

    Node(int d) {
        data = d;
        next = null;
    }
}
*/

class Solution {
    public ArrayList<Node> splitList(Node head) {
        // code here
        //jab ayi beech se faadne ki baat hum haazir hue two pointers slow and fast k saath
        
        Node slow=head;
        Node fast=head;
        
      //find the middle of linked list 
      while(fast.next!=head && fast.next.next!=head){
          slow=slow.next;
          fast=fast.next.next;
      }
      
      //fast moved to last node
      if(fast.next.next==head){
          fast=fast.next;    //here odd or even is counted 
      }
      
      //now we will break the linked list into two halves 
      Node head1=head;
      Node head2=null;
      if(head.next!=head){   //matlab 1st list me  1 se jada nodes hain
          head2=slow.next;       //so after the middle nodes are there 
      }
      
      fast.next=slow.next; //ban gya dusra circular list 
      slow.next=head; //ban gy pehla circular list
      
  ArrayList<Node> result =new ArrayList<>();
  result.add(head1);
  result.add(head2);
return result;
      
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna