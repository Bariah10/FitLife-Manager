import java.io.File;
import java.util.Scanner;

public class test{
	
	static Gym gym=new Gym("FIT-LIFE","Riyadh, HITTEN");

	public static void main(String[] args) {
		// TODO Auto-generated method stub

      File f = new File("Persons.dat");
      File f2 = new File("Subscription.dat");
      if( f.exists() && f2.exists() )
         {gym.readAllData();}

      FirstFrame frame = new FirstFrame();
      frame.setVisible(true);

	}
}
