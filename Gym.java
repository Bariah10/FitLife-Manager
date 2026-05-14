import java.io.*;
public class Gym  implements InputOutPutInterface {

	//---------------------------------------------------------
	     //attributes

	     private String GymName;
	     private String GymAddress;

	     Node headPerson;

	     private Subscription[] subscription;
	     private int NumOfSubscription;

	//---------------------------------------------------------
      //constructor
      
      public Gym (String GymName,String GymAddress)
      {
         this.GymName=GymName;
         this.GymAddress=GymAddress;
         headPerson = null;
         
         subscription= new Subscription[100];
         //counter of subscription
         NumOfSubscription=0;
	    }


	 //Person 
	//---------------------------------------------------------
      //count person

      public int countPersons()
      {  //no node
         if (headPerson == null)
	      return 0;
         //--------
	      int count = 0;
	      Node current = headPerson;
	      while (current != null)
         {count++;
	       current = current.getNext();}
	      return count;
	    }
	     
   //---------------------------------------------------------
      // add person
      public boolean addPerson(Person p) 
      {
         if (countPersons() < 110) 
         {
            Node n = new Node(p);
	         n.setNext(headPerson);
	         headPerson = n;
	         return true;
	       }
	         return false;
	     }

   //---------------------------------------------------------
      //delete person
      
      public boolean deletePerson(int id) 
	   {  //no person
         if (headPerson == null)
	         return false;
         
	    	if (((Person) headPerson.getData()).getID() == id)
         {
	    	   headPerson = headPerson.getNext();  //remove the head node
	    		return true;
	    	}

         Node prev = headPerson;
	    	Node current = headPerson.getNext();

	    	while (current != null) 
         {
	    	   if (((Person) current.getData()).getID() == id) 
            {
	    		   prev.setNext(current.getNext());
	    		   return true;
	    		 }//if
             
	    		 prev = current;
	    		 current = current.getNext();
	    	 }//while
          return false;
      }//end of method delete
	    
   //---------------------------------------------------------
      //find and return person
	 
      public Person findPerson(int ID)
	   {
         if(headPerson==null)
            return  null;
         Node current=headPerson;
	      while(current!=null)
         {
	         if(current.getData().getID()==ID)
	        	   return current.getData();
	         current=current.getNext();
	      }
	      return null;
	    }

   //---------------------------------------------------------
      // searching methods ( method to search for trainer ) 

      public String searchTrainer(int ID)
      {
         Person person = findPerson(ID);
	    	if (person != null) 
         {return person.toString();} 
         else 
         {return"Sorry, There is no trainer with this ID";}
      }




	 //Subscription Array
   //---------------------------------------------------------
      //add members to array of subscription

      public boolean addSub(Subscription s)
      {  //to make sure that the array isn't full
         if (NumOfSubscription< subscription.length)
         { //Composition
            subscription[NumOfSubscription]= new Subscription(s);
            NumOfSubscription++;
            return true;
         }
         return false;
      }

   //---------------------------------------------------------
      // method to find the index in subscription
      
      public  Member findSubscription (int ID) 
      {
         for (int i = 0; i < NumOfSubscription; i++) 
         {
            if(subscription[i].getMembers().getID() == ID)
	    	      return subscription[i].getMembers();
	    	}
	    	return null;
      }//end of method

   //---------------------------------------------------------
      //searching methods ( method to search for subscription )

      public String searchMember(int ID) 
      {
         Member member = findSubscription(ID);
	    	if(member!= null) 
         {return member.toString();} 
         else 
         {return "Sorry, There is no member with same ID.";}
	   }

   //---------------------------------------------------------
      //delete subscription from the array
      
      public boolean deleteSubscription (int ID)
	   {int loc=-1;
         for (int i = 0; i < NumOfSubscription; i++)
          {if (subscription[i].getMembers().getID() == ID)
          { loc=i;}
            }

         if (loc != -1)
         {// Shift elements to remove the subscription
            for (int i = loc; i < NumOfSubscription - 1; i++) 
               {subscription[i] = subscription[i + 1];}
            subscription[NumOfSubscription - 1] = null;
	         NumOfSubscription--;
	         return true;
	      }
	      return false;
      }

   //---------------------------------------------------------
      // setters and getter methods
      public String getGymName()
      {return GymName;}
      
      public void setGymName(String gymName)
      {GymName = gymName;}
      
      public String getGymAddress()
      {return GymAddress;}

      public void setGymAddress(String gymAddress)
      {GymAddress = gymAddress;}
      
   
      public Trainer[] getTrainer() 
      {
         Trainer[] trainers = new Trainer[110];
         int j = 0;
         Node current = headPerson;
         while (current != null) {
         if (current.getData() instanceof Trainer) {
             trainers[j++] = (Trainer) current.getData();
            }
         current = current.getNext();
         }
         return trainers;
      }
	 
      public Subscription[] getSubscribtion()
      {return subscription;}
        
      public void setSubscription(Subscription[] subscription)
      {this.subscription = subscription;}

      public int getNumOfSubscription()
      {return NumOfSubscription;}

      public void setNumOfSubscription(int numOfSubscription)
      {NumOfSubscription = numOfSubscription;}

      public Person[] getAllAvailablePersons() {
	         Person[] list = new Person[countPersons()];
	         int j = 0;
	         Node current = headPerson;
	         while (current != null) {
	             if (((Person) current.getData()).isAvaliable())
	                 list[j++] = (Person) current.getData();
	             current = current.getNext();
	         }
	         return list;
	     }
	     
   //---------------------------------------------------------
      public void saveAllInfo() 
      {//checked exception
		   try 
         {
            File out = new File(fileOutput);
            FileOutputStream fos = new FileOutputStream(out);
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(headPerson);
            oos.close();
   
            File out2 = new File("Subscription.dat");
            FileOutputStream fos2 = new FileOutputStream(out2);
            ObjectOutputStream oos2 = new ObjectOutputStream(fos2);
            oos2.writeInt(NumOfSubscription);
            oos2.writeObject(subscription);
            oos2.close();
         } 
         catch (IOException e) 
         {
	         System.out.println(e.toString());
	      }
	    }
		 
   //---------------------------------------------------------
      public void readAllData() 
      {//checked exception
         try 
         {
            File f = new File(fileOutput);
            FileInputStream ff = new FileInputStream(f);
            ObjectInputStream in = new ObjectInputStream(ff);
            headPerson = (Node) in.readObject();
            in.close();
   
            File f2 = new File("Subscription.dat");
            FileInputStream ff2 = new FileInputStream(f2);
            ObjectInputStream in2 = new ObjectInputStream(ff2);
            NumOfSubscription = in2.readInt();
            subscription = (Subscription[]) in2.readObject();
            in2.close();

	         System.out.print("All data has been loaded successfully");
	        } 
           catch (ClassNotFoundException | IOException ex)
           {
	            System.out.println(ex.toString());
	        }
	    }
       
   //---------------------------------------------------------
   }//end of the class 