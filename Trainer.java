public class Trainer extends Person{

   //--------------------------------------------------------
    //attributes
    
    private String Specialty;

   //---------------------------------------------------------
    //constructor

    public Trainer(String name,int ID, String Specialty)
    {
      super(name,ID);

      this.Specialty=Specialty;
    }

   //---------------------------------------------------------
    //setters and getters

    public String getSpecialty()
    {return Specialty;}

    public void setSpecialty(String specialty)
    {Specialty = specialty;}

   //---------------------------------------------------------    
    //to string

    public String toString()
    {
     return  "Name: " + super.getName() + "\n"+

               "ID: " + super.getID() + "\n"+

               "Specialty: " + Specialty;
    }

//---------------------------------------------------------    
}//end of class trainer