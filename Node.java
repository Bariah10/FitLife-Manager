import java.io.Serializable;
public class Node implements Serializable{

   //---------------------------------------------------------
      //attribute
      
      private Person data;
      private Node next;
      
   //---------------------------------------------------------
     //constructor
  
      public Node(Person obj) 
      {
      	data=obj;
      	next=null;
   	}
      
   //---------------------------------------------------------
     //setters and getters
           
      public void setNext(Node nextPtr) 
      {next = nextPtr;}
      
      public Node getNext() 
      {return next;}
      
      public void setData(Person obj) 
      {data = obj;}
      
      public Person getData()
       {return data;}
  
	//---------------------------------------------------------
      }//end of class node