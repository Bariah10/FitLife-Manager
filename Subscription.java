public class Subscription {

   //---------------------------------------------------------
      //attribute
      private Member members;
      
	//---------------------------------------------------------
      //constructor
      
      public Subscription(Member member)
      {
         this.members=member;    
      }

	//---------------------------------------------------------
      //copy constructor
	   public Subscription( Subscription s)
	   {
	      members=s.members;
	   }
      
	//---------------------------------------------------------
      //setters and getters
	   public Member getMembers()
	   {return members;}
      
	   public void setMembers(Member members)
	   {this.members = members;}

	//---------------------------------------------------------
	     }//end of class subscription
