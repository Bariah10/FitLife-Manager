public class Person {

   //---------------------------------------------------------
     //attributes

     protected String name;

     protected int ID;

   //---------------------------------------------------------
     //constructor
     public Person(String name,int ID)
     {
       this.name=name;

       this.ID=ID;
     }
     
      public boolean isAvaliable() 
	    {
	   	 return true;
	     }

   //---------------------------------------------------------
     //setters and getters

     public void setName(String name)
     {this.name = name;}

     public String getName()
     {return name;}
 
     public int getID()
     {return ID;}

     public void setID(int iD)
     {ID = iD;}
     
   //---------------------------------------------------------
     //to string

     public String toString()
     {
       return  "name= " + name +"\n"+

                "ID=" + ID +"\n";
     }

   //---------------------------------------------------------
   }//end of class person





