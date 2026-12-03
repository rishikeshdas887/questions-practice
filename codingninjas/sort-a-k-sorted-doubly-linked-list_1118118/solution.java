import java.util.* ;
import java.io.*; 
/****************************************************************

    Following is the class structure of the Node class:

      class Node<T> {
    	T data;
    	Node<T> next;
    	Node<T> prev;

    	public Node(T data) {
        	this.data = data;
    	}
	}

*****************************************************************/
public class Solution {

	public static Node<Integer> sortedDll(Node<Integer> head, int k) {
		// Write your code here.
PriorityQueue<Node<Integer >> ans=new PriorityQueue<>((a,b)-> a.data -b.data);
		//check the emptiness of the list 
      if(head==null){
		  return head;
	  }
//make new pointers 
	  Node temp=null;
	  Node curr=head;
	  Node newHead=null;


//check 
	  for (int i=0 ; i<=k && curr!=null ; i++ ){
		  ans.add(curr);  //first adding , to avoid  skipping of the present curr
		  curr=curr.next;
	  }
while(!ans.isEmpty()){

	Node minNode=ans.poll();
	if(newHead==null){
         newHead=minNode;
		 minNode.prev=null; //because the minNode is a part of original list and its prev is pointing towards a certain node in the original list 
	
	     //the prev operation is done only 1 time in the starting only
	}else{
		temp.next=minNode;
		minNode.prev=temp;
	}

	temp=minNode; //temp le lega minNode

	if(curr!=null){
		ans.add(curr); //again , here it is done to avoid skipping the present node 
		curr=curr.next;


	}

}

temp.next=null;
return newHead;
	}

}
