public class PremiumMember extends Member {

   //---------------------------------------------------------
      //attribute
      private boolean AccessLounge;
     
   //---------------------------------------------------------
      //constructor

      public PremiumMember(String name,int ID, int PhoneNumber, boolean PersonalTrainer, int NumOfMonth, boolean AccessLounge)
	     {
          super(name,ID, PhoneNumber,PersonalTrainer,NumOfMonth);
          this.AccessLounge=AccessLounge;
	     }
        
   //---------------------------------------------------------
      //method to calculate price
      
      public double CalculatePrice()
	     {  
          double total=800*super.getNumOfMonth();
          
          if(AccessLounge)
          total+=200;
          
          return total;
	     }

   //---------------------------------------------------------
      //setters and getters
      
      public boolean isAccessLounge()
      {return AccessLounge;}
     
      public void setAccessLounge(boolean accessLounge)
      {AccessLounge = accessLounge;}

   //---------------------------------------------------------
      //to string

     public String toString()
     {
          return  super.toString()+
                  "AccessLounge=" + AccessLounge;
     }

//---------------------------------------------------------
   }//end of class PremiumMember