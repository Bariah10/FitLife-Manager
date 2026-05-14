import javax.swing.*;//frame
import java.awt.*;
import java.awt.event.*;
import java.io.* ; 
import java.util.* ;
public class CustomerFrame extends JFrame implements ActionListener{
   
   //Declares 5 button variables
   JButton subscribeButton, cancelButton, searchButton, backButton, exitButton;
   //labels:for title
   JLabel jLabelTitle;
   //Declares a Container which holds all the GUI components (like buttons)
   Container contentPane;
   
   //---------------------------------------------------------
   //constructor
   public CustomerFrame()
   {
      contentPane = getContentPane();
      contentPane.setLayout(null);

      setTitle("Customer Menu");
      setLocation(200, 100);
      setResizable(false);
      setSize(500, 400);
      contentPane.setBackground(new Color(230, 230, 250)); 
      this.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

      jLabelTitle = new JLabel("Customer Menu :");
      jLabelTitle.setFont(new Font("Segoe UI", Font.ITALIC, 26));
      jLabelTitle.setBounds(50, 20, 400, 50);
      contentPane.add(jLabelTitle);
      //Subscribe buttom
      subscribeButton = new JButton("Subscribe");
      subscribeButton.setBounds(20, 150, 150, 30);
      contentPane.add(subscribeButton);
      subscribeButton.addActionListener(this);
      //Cancel buttom
      cancelButton = new JButton("Cancel Subscription");
      cancelButton.setBounds(170, 150, 150, 30);
      contentPane.add(cancelButton);
      cancelButton.addActionListener(this);
      //Search buttom
      searchButton = new JButton("Search Subscription");
      searchButton.setBounds(320, 150, 150, 30);
      contentPane.add(searchButton);
      searchButton.addActionListener(this);
      //Back buttom
      backButton = new JButton("Back");
      backButton.setBounds(170, 250, 70, 30);
      contentPane.add(backButton);
      backButton.addActionListener(this);
      //Exit buttom
      exitButton = new JButton("Exit");
      exitButton.setBounds(250, 250, 70, 30);
      contentPane.add(exitButton);
      exitButton.addActionListener(this);
   }//end of constructor

   //---------------------------------------------------------
   //Handles button click events 
   public void actionPerformed(ActionEvent event) 
   {
      if (event.getSource().equals(subscribeButton)) 
      {//unchecked exception
         try 
         {  //get name from user
            String name = JOptionPane.showInputDialog(this, "Enter your name:");
            if (name == null || name.trim().isEmpty()) 
            {
               JOptionPane.showMessageDialog(this, "Invalid name.");
               return;
             }
             //get id & phone num& num of sub from user
             int id = Integer.parseInt(JOptionPane.showInputDialog(this, "Enter your ID:"));
             int phone = Integer.parseInt(JOptionPane.showInputDialog(this, "Enter your phone number:"));
             int months = Integer.parseInt(JOptionPane.showInputDialog(this, "Enter number of months:"));

             String[] options = {"Regular", "Premium"};
             int type = JOptionPane.showOptionDialog(this, "Select type of subscription:", "Subscription Type",
             JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, options, options[0]);

             if (type == -1) 
             {
               JOptionPane.showMessageDialog(this, "Subscription type not selected.");
               return;
              }

              boolean personalTrainer = false;
              int trainerOption = JOptionPane.showConfirmDialog(this, "Do you want a personal trainer?", "Personal Trainer",
              JOptionPane.YES_NO_OPTION);
              if (trainerOption == JOptionPane.YES_OPTION)
              {personalTrainer = true;}

               boolean extraOption = false;
               if (type == 0)
               { // Regular
                  int lockerOption = JOptionPane.showConfirmDialog(this, "Do you want a locker?", "Locker",
                  JOptionPane.YES_NO_OPTION);
                  if (lockerOption == JOptionPane.YES_OPTION) 
                  {extraOption = true;}
                  Person obj = new RegularMember(name, id, phone, personalTrainer, months, extraOption);
                  Subscription sub = new Subscription((Member) obj);
                  if (test.gym.addPerson(obj) && test.gym.addSub(sub))
                  {JOptionPane.showMessageDialog(this, "Subscription completed! Total price: " + ((RegularMember) obj).CalculatePrice());}
                } 
                else if (type == 1) 
                { // Premium
                  int loungeOption = JOptionPane.showConfirmDialog(this, "Do you want lounge access?", "Lounge Access",
                  JOptionPane.YES_NO_OPTION);
                  if (loungeOption == JOptionPane.YES_OPTION)
                  {extraOption = true;}
                   Person obj = new PremiumMember(name, id, phone, personalTrainer, months, extraOption);
                   Subscription sub = new Subscription((Member) obj);
                   if (test.gym.addPerson(obj) && test.gym.addSub(sub)) 
                   {JOptionPane.showMessageDialog(this, "Subscription completed! Total price: " + ((PremiumMember) obj).CalculatePrice());}
                }
            } 
            catch (NumberFormatException e) 
            {JOptionPane.showMessageDialog(this, "Invalid input! Please enter numbers correctly.");} 
            catch (Exception e) 
            {JOptionPane.showMessageDialog(this, "Error occurred: " + e.getMessage());}
        }
      // ====================================================
      //cancel
      else if (event.getSource().equals(cancelButton)) 
      {//unchecked exception
         try 
         {
            int id = Integer.parseInt(JOptionPane.showInputDialog(this, "Enter Subscription ID to cancel:"));
            if (test.gym.deleteSubscription(id) && test.gym.deletePerson(id))
            {JOptionPane.showMessageDialog(this, "Subscription cancelled successfully.");}
            else 
            {JOptionPane.showMessageDialog(this, "Subscription not found.");}
         } 
         catch (NumberFormatException e) 
         {JOptionPane.showMessageDialog(this, "Invalid ID entered.");}
       }
        
    	
      // ====================================================
      //search
      else if (event.getSource().equals(searchButton))
      {//unchecked exception
         try 
         {
            int id = Integer.parseInt(JOptionPane.showInputDialog(this, "Enter Subscription ID to search:"));
            String result = test.gym.searchMember(id);
            JTextArea area = new JTextArea(result);
            area.setEditable(false);
            JOptionPane.showMessageDialog(this, new JScrollPane(area), "Search Result", JOptionPane.INFORMATION_MESSAGE);
          } 
          catch (NumberFormatException e) 
          {JOptionPane.showMessageDialog(this, "Invalid ID entered.");}
      }//if end
      
      // ====================================================
      //back
      else if (event.getSource().equals(backButton))
      {this.setVisible(false);}
        
      // ====================================================
      //exit
        else if (event.getSource().equals(exitButton)) 
        {
         test.gym.saveAllInfo();
         JOptionPane.showMessageDialog(this, "All data has been saved.\nGoodbye!");
         System.exit(0);
        }

    	
    }

   //-------------------------------------------------------
   }//end of the class
