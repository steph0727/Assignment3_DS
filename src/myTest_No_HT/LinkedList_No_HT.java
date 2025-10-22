package myTest_No_HT;
// Name:		 Stephanie Zuniga Lora
// Class:	     CS 3305/Section02
// Term:		 Fall 2025
// Instructor:   Maxwell Bradley
// Assignment:   3
// IDE Name:	 IntelliJ
/*
  This class define a linked list that stores integer values.
  The class does NOT use Head and Tail pointer as the textbook class deos.
*/

public class LinkedList_No_HT
{
   public Node ListName;

   //constructor method to create a list object with a specifc name.
   public LinkedList_No_HT()
   {
      ListName = null;
   }
  
   //method add node to end of list
   public void addLastNode(int data) 
   {
      if (ListName == null) 
         ListName = new Node(data); //one node list
      else 
      {
         Node temp = ListName;
         while (temp.next != null) 
         {
            temp = temp.next;
         }
         
         temp.next = new Node(data); //link new node as last node
      }
   }
  
   //======== Your part to complete for this assignment =========


   //method #1: add first node
   public void addFirstNode(int data)
   {
      Node newNode = new Node(data);//creates new node
      newNode.next = ListName;//sets newNode to point at listName
      ListName = newNode;//listName is now newNode

   }

   //method #2: add node at index
   public void addAtIndex(int index, int data)
   {
         Node newNode = new Node(data);
         Node temp = ListName;//starts at first node
         for (int i = 0; i < index - 1; i++) {
            temp = temp.next;//moves forward
         }
         newNode.next = temp.next;//new node point to current node
         temp.next = newNode;//previous node now points to new node

   }
      
      
   //method #3: remove first node
   public void removeFirstNode()
   {
      ListName = ListName.next;//Current node is now next node so previous gets deleted
   }
      
   //method #4: remove last node
   public void removeLastNode()
   {
      if (ListName.next==null){// if the node after the current is null then there is only one value
         ListName = null;//makes node null to delete "last node"
      }
      else {
   Node temp= ListName;
      while (temp.next.next!=null){// while the node after the next is not null then it keeps going until it stops at 2nd to last
         temp = temp.next;// moves forward
      }
      temp.next = null;}

   }

   //method #5: remove node at index
   public void removeAtIndex(int index)
   {
      Node temp = ListName;//stats at first node
      for (int i = 0; i <index-1; i++){//traverses to node right before the one to remove
         temp = temp.next;// moves forward
      }
      temp.next = temp.next.next; // skips over the node at the index

   }
          
   //method #6: countNodes
   public int countNodes()
   {
      int listSize= 0;//"counter"
      Node temp = ListName;
      while (temp!=null){// as long as listName isn't empty it add to the count
         listSize++;//adds 1 to count
         temp = temp.next;//moves forward
      }
      return listSize;
   }

   
   //method #7: printInReverse (must be a Recursive method)
   public void printInReverseRecursive(Node L)
   {
      if (L==null){//base case stops once node is null
         return;
      }
      printInReverseRecursive(L.next);//sends in node after node until hits the base case
      System.out.print(L.data+"  ");// prints out the data in each node in reverse
      }

   //completed

   //================= end of your part ==============

   //method to print out the list
   public void printList() 
   {
      Node temp;
      temp = ListName;
      while (temp != null)
      {
         System.out.print(temp.data + "   ");
         temp = temp.next;
      }
   }
  
   //class to create nodes as objects
   private class Node
   {
      private int data;  //data field
      private Node next; //link field
       
      public Node(int item) //constructor method
      {
         data = item;
         next = null;
      }
   }
}

