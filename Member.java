public abstract class Member extends Person {

	//---------------------------------------------------------
     //attribute
     
     protected int PhoneNumber;
     protected boolean PersonalTrainer;
     protected int NumOfMonth;

	//---------------------------------------------------------
     //constructor

     public Member(String name,int ID, int PhoneNumber, boolean PersonalTrainer, int NumOfMonth)
     {
        super(name,ID);
        this.PhoneNumber=PhoneNumber;
        this.PersonalTrainer=PersonalTrainer;
        this.NumOfMonth=NumOfMonth;
     }

	//---------------------------------------------------------
     //abstract method

     public abstract double CalculatePrice();

	//---------------------------------------------------------
     //setters and getters

     public int getPhoneNumber()
     {return PhoneNumber;}
 
     public void setPhoneNumber(int phoneNumber)
     {PhoneNumber = phoneNumber;}
     
    
     public boolean isPersonalTrainer()
     {return PersonalTrainer;}
 
     public void setPersonalTrainer(boolean personalTrainer)
     {PersonalTrainer = personalTrainer;}


     public int getNumOfMonth()
     {return NumOfMonth;}

     public void setNumOfMonth(int numOfMonth)
     {NumOfMonth = numOfMonth;}
 
	//---------------------------------------------------------
     //to string
     
     public String toString()
     {
       return  super.toString()+
               "PhoneNumber= " + PhoneNumber +"\n" +
               "PersonalTrainer= " + PersonalTrainer +"\n"+
               "NumOfMonth=" + NumOfMonth +"\n";
     }
	 
	//---------------------------------------------------------
      }//end of class member