/*
class Node {
    int data;
    Node next;

    Node(int x) {
        data = x;
        next = null;
    }
} */

class Solution {
    public Node sortedInsert(Node head, int data) {
        // code here
        Node newNode=new Node(data);
        
        if(head==null){
            newNode.next=newNode;//if the new node is the last node it must point to itself 
            return newNode;   
        }
        
        
        
        //step 1: insert before head
        if(head.data>=data){
            Node last=head;
        
        while(last.next!=head){
            last=last.next;
        }
        last.next=newNode;
        newNode.next=head;
        
        return newNode;
    }
        //step 2 : insertion position
        Node curr=head;
        
        while(curr.next!=head && curr.next.data < data){
            
            curr=curr.next;
           
            
        }
          
          newNode.next=curr.next;
         curr.next=newNode;
        
        return head;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna