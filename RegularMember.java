public class RegularMember extends Member {

   //---------------------------------------------------------
    //attribute
    
    private boolean HasLocker;

   //---------------------------------------------------------
    //constructor

    public RegularMember(String name,int ID, int PhoneNumber, boolean PersonalTrainer, int NumOfMonth, boolean HasLocker )

    {
      super(name,ID, PhoneNumber,PersonalTrainer, NumOfMonth);

      this.HasLocker=HasLocker;
    }

   //---------------------------------------------------------
    //method to calculate price
    
    public double CalculatePrice()

    {  
    	double total=800*super.getNumOfMonth();
      
         if(HasLocker)
         total+=60;
         
         return total;
    }

   //---------------------------------------------------------
    //setters and getters

    public boolean isHasLocker()

    {return HasLocker;}

    public void setHasLocker(boolean hasLocker)

    {HasLocker = hasLocker;}

   //---------------------------------------------------------
    //to string
    
    public String toString()

    {
         return    super.toString()+
                  "HasLocker=" + HasLocker;
    }

   //---------------------------------------------------------
    }//end of class RegularMember