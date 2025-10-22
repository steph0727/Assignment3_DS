package myTest_No_HT;
// Name:		 Stephanie Zuniga Lora
// Class:	     CS 3305/Section02
// Term:		 Fall 2025
// Instructor:   Maxwell Bradley
// Assignment:   3
// IDE Name:	 IntelliJ


import java.util.Scanner;

public class myTest_No_HT
{
   public static void main (String[] args)
   {
      LinkedList_No_HT myList = new LinkedList_No_HT(); //create a list object
   
      /*for (int i=1; i <= 5; i++) //add 5 nodes to the list
      {
         myList.addLastNode(i*10);
      } 
      
      //print out the list content
      System.out.print("\nMy test list values are:  ");
      myList.printList();
      System.out.println();*/

      Scanner sc = new Scanner(System.in);
      int option = 0;

      do {
         System.out.print("""

                 ---------MAIN MENU--------
                 1 – Add First Node
                 2 – Add Last Node
                 3 – Add At Index
                 4 – Remove First Node
                 5 – Remove Last Node
                 6 – Remove At Index
                 7 – Print List Size
                 8 – Print List Forward
                 9 – Print List In Reverse
                 10- Exit program

                 Enter option number:""");
         option = sc.nextInt();
         if (option<0 || option>10){
            System.out.println("Invalid Option.");
         }

         switch (option){
            case 1:
               System.out.print("Enter Value: ");
               int addFirstNode = sc.nextInt();
               System.out.print("\nAdding value "+addFirstNode+" as first node."+
                       "\nList content before adding "+addFirstNode+" is: ");
               myList.printList();
               myList.addFirstNode(addFirstNode);
               System.out.print("\nList content after adding "+addFirstNode+" is: ");
               myList.printList();
               System.out.println();
               break;
            case 2:
               System.out.print("Enter Value: ");
               int addLastNode = sc.nextInt();
               System.out.print("\nAdding value "+addLastNode+" as last node."+
                       "\nList content before adding "+addLastNode+" is: ");
               myList.printList();
               myList.addLastNode(addLastNode);
               System.out.print("\nList content after adding "+addLastNode+" is: ");
               myList.printList();
               System.out.println();
               break;
            case 3:
               System.out.print("Enter Value: ");
               int addNodeAtIndex = sc.nextInt();
               System.out.print("Index:");
               int addIndex = sc.nextInt();
               if (addIndex<0|| addIndex > myList.countNodes()){
                  System.out.println("Invalid Index, try again.");
                  break;
               }
               System.out.print("\nAdding value "+addNodeAtIndex+" at index "+addIndex+"."+
                       "\nList content before adding "+addNodeAtIndex+" is: ");
               myList.printList();
               System.out.print("\nList content after adding "+addNodeAtIndex+" is: ");
               myList.addAtIndex(addIndex,addNodeAtIndex);
               myList.printList();
               System.out.println();

               break;
            case 4:
               if (myList.countNodes()==0){
                  System.out.println("List is Empty. ");
                  break;
               }
               System.out.println("Method removeFirstNode()");
               System.out.print("List content before removing first node: ");
               myList.printList();
               myList.removeFirstNode();
               System.out.println();
               System.out.print("List content after removing first node: ");
               myList.printList();
               System.out.println();
               break;
            case 5:
               if (myList.countNodes()==0){
                  System.out.println("List is Empty. ");
                  break;
               }
               System.out.println("Method removeLastNode()");
               System.out.print("List content before removing last node: ");
               myList.printList();
               myList.removeLastNode();
               System.out.println();
               System.out.print("List content after removing last node: ");
               myList.printList();
               System.out.println();
               break;
            case 6:
               System.out.print("Remove Index: ");
               int remIndex = sc.nextInt();
               if (myList.countNodes()==0){
                  System.out.println("List is Empty.");
                  break;
               }
               else if (remIndex<0|| remIndex > myList.countNodes()){
                  System.out.println("Invalid Index, try again.");
                  break;}
               else{
                  System.out.println("Removing content from index "+remIndex+".");
               System.out.print("List content before removing index "+remIndex+": ");
               myList.printList();
               myList.removeAtIndex(remIndex);
               System.out.println();
               System.out.print("List content after removing index "+remIndex+": ");
               myList.printList();
               System.out.println();}
               break;
            case 7:
               int listSize = myList.countNodes();
               System.out.println("List size : "+listSize);
               break;
            case 8:
               System.out.print("List Content Forward: ");
               myList.printList();
               System.out.println();
               break;
            case 9:
               System.out.print("List Content In Reverse: ");
               myList.printInReverseRecursive(myList.ListName);
               System.out.println();
               break;
         }

      }while (option!=10);
      System.out.println("Exiting program....");
   } 
}
    
