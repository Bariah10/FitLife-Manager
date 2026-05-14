import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.* ; 
import java.util.* ;

//---------------------------------------------------------
// The class FirstFrame extends JFrame to create a GUI window
// and implements ActionListener to handle button click events
public class FirstFrame extends JFrame implements ActionListener {

   //---------------------------------------------------------
   //Declares three button variables
   JButton jButtonManager,jButtonCustomer,jButtonExit;
   //three labels: tow for title, one for image
   JLabel jLabeltitle1,jLabeltitle2,jLabelImage;
   //Declares a Container which holds all the GUI components (like buttons)
	Container contentPane;
	
   //---------------------------------------------------------
   //constructor
	public FirstFrame()
   {
      contentPane = getContentPane( );
		contentPane.setLayout(null);
		setTitle ("Gym Reservation system");
		setLocation (200, 150);
		setResizable (false);
		setSize(700, 400);
      contentPane.setBackground(new Color(205, 235, 245));
		this.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
      //image
		jLabelImage = new JLabel(new ImageIcon ("/Users/mashael/Desktop/113/gymphoto.jpeg" ) ) ;
		jLabelImage.setBounds(300 , 100 , 225 , 225 ) ; 
		contentPane.add(jLabelImage );
      //title
		jLabeltitle1 = new JLabel("FIT-LIFE Gym System : ");
		jLabeltitle1.setFont(new java.awt.Font("Georgia", 1, 36)); 
		jLabeltitle1. setBounds(50 , 20 , 500 , 50 ) ; 
		contentPane.add(jLabeltitle1 );
      
      jLabeltitle2 = new JLabel("Login as.. ");
		jLabeltitle2.setFont(new java.awt.Font("Georgia", 1, 20)); 
		jLabeltitle2. setBounds(50 ,115 , 500 , 50 ) ; 
		contentPane.add(jLabeltitle2 );
      
      //---------------
      //customer buttom
		jButtonCustomer = new JButton("Customer"); 
		jButtonCustomer. setBounds(30 , 160 , 120 , 30 ) ; 
		contentPane.add(jButtonCustomer );
		jButtonCustomer.addActionListener(this);

      //---------------
      //manager buttom
		jButtonManager = new JButton("Manager"); 
		jButtonManager. setBounds(150, 160 , 120 , 30 ) ; 
		contentPane.add(jButtonManager );
		jButtonManager.addActionListener(this);
      
      //---------------
      //exit buttom
		jButtonExit = new JButton("Exit"); 
		jButtonExit. setBounds(85 , 200 , 120 , 30 ) ; 
		contentPane.add(jButtonExit );
		jButtonExit.addActionListener(this);
      
		}//end of constructor
      
      
       //---------------------------------------------------------
      // Handles button click events 
      public void actionPerformed(ActionEvent event)
      {  //---------------
         //If the "Customer" button is clicked, open the CustomerFrame
		   if(event.getSource().equals( jButtonCustomer))
          {CustomerFrame cFram = new CustomerFrame() ; 
		    cFram.setVisible(true);}
          
          //---------------
         //If the "Manager" button is clicked(and the password is correct), open the ManagerFrame
		   else if(event.getSource().equals( jButtonManager))
            {
             String pass = "1234" ; 
		       String str = JOptionPane.showInputDialog("Enter PassWord") ; 
		       if( str.equals(pass))
		         {ManagerFrame aFram = new ManagerFrame() ; 
		         aFram.setVisible(true);}
         
		       else
		         JOptionPane.showMessageDialog(this, "invalid passWord");
		      }
          //--------------- 
         //If the "Exit" button is clicked, close the application 
		   else if(event.getSource().equals( jButtonExit))
            {
		      test.gym.saveAllInfo(); 
		      JOptionPane.showMessageDialog(this, "save all data is done. \n good by.");
		 
		      System.exit(0);//exit program
		      }
		   }// end actionPerformed
   //-------------------------------------------------------
   }//end of the class
