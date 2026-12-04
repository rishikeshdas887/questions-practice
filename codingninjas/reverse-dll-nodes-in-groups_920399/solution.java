import java.util.* ;
import java.io.*; 
/*********************************************************

    Following is the Binary Tree node structure:

    class Node {
        public int data;
        public Node next;
        public Node prev;

        Node(int data) {
            this.data = data;
            this.next = null;
            this.prev = null;
        }
    }
    
************************************************************/

public class Solution {
    public static Node reverseDLLInGroups(Node head, int k) {
  //edge case always first       
  if(head==null){
   return head ;
  }

  int count =0;
  Node newHead=null;
  Node curr=head;

//1.first we have to go to till k nodes 
while(curr!=null && count != k){
    Node next=curr.next;
    curr.next=curr.prev;
    curr.prev=next;
    newHead=curr;
    curr=next; 
   count++;
}
//2.bacha hua nodes ko list mein jodo reverse kar k 
if(curr!=null){
    Node rest=reverseDLLInGroups(curr,k);
    head.next=rest;  //last node ko pichla group ka , naye group ka 1st se joro 
    rest.prev=head; //naye group ka 1st  joro  pichla group kalast node 
}

else{  //if no nodes present curr==null
   head.next=null;
}

newHead.prev=null;  //as newHead should be 
return newHead;

    










    }
}
