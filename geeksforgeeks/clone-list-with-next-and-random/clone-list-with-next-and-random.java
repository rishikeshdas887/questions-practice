/* Structure of Linked List Node
class Node {
    int data;
    Node next;
    Node random;

    Node(int x) {
        data = x;
        next = null;
        random = null;
    }
}*/

import java.util.*;
class Solution {
    public Node cloneLinkedList(Node head) {
        // code here
        if(head==null){
            return head;
        }
      
        HashMap<Node , Node> map = new HashMap<>();
        
        //1.har node ka copy banao
          Node curr=head;
        while(curr!=null){
            map.put(curr, new Node(curr.data));
            curr=curr.next;
        }
        
        //2.next and random jodo
        curr=head;
        while(curr!=null){
            map.get(curr).next=map.get(curr.next);
            map.get(curr).random=map.get(curr.random);
            
            curr=curr.next;
        }
        return map.get(head);
    }
}