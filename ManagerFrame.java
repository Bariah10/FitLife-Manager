import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.* ; 
import java.util.* ;
public class ManagerFrame extends JFrame implements ActionListener {

   //Declares 6 button variables
   JButton addTrainerButton, removeTrainerButton, searchTrainerButton, viewTrainerButton, backButton, exitButton;
   //labels:for title
   JLabel jLabelTitle;
   //Declares a Container which holds all the GUI components (like buttons)
   Container contentPane;

   //---------------------------------------------------------
   //constructor
   public ManagerFrame() 
   {
      contentPane = getContentPane();
      contentPane.setLayout(null);
      setTitle("Manager Menu");
      setLocation(200, 100);
      setResizable(false);
      setSize(500, 400);
      contentPane.setBackground(new Color(230, 230, 250)); 
      this.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

      jLabelTitle = new JLabel("Manager Menu :");
      jLabelTitle.setFont(new Font("Segoe UI", Font.ITALIC, 26));
      jLabelTitle.setBounds(50, 20, 400, 50);
      contentPane.add(jLabelTitle);
      //Add Trainer buttom
      addTrainerButton = new JButton("Add Trainer");
      addTrainerButton.setBounds(20, 150, 150, 30);
      contentPane.add(addTrainerButton);
      addTrainerButton.addActionListener(this);
      //Remove Trainer buttom
      removeTrainerButton = new JButton("Remove Trainer");
      removeTrainerButton.setBounds(170, 150, 150, 30);
      contentPane.add(removeTrainerButton);
      removeTrainerButton.addActionListener(this);
      //Search Trainer buttom
      searchTrainerButton = new JButton("Search Trainer");
      searchTrainerButton.setBounds(320, 150, 150, 30);
      contentPane.add(searchTrainerButton);
      searchTrainerButton.addActionListener(this);
      //View All Trainer buttom
      viewTrainerButton = new JButton("View All Trainers");
      viewTrainerButton.setBounds(170, 200, 150, 30);
      contentPane.add(viewTrainerButton);
      viewTrainerButton.addActionListener(this);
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
   }
   
   //---------------------------------------------------------
   //Handles button click events 
   public void actionPerformed(ActionEvent event) 
   {  //add trainer
      if (event.getSource().equals(addTrainerButton)) 
      {
         try 
         {  //get name from user
            String name = JOptionPane.showInputDialog(this, "Enter Trainer Name:");
            if (name == null || name.trim().isEmpty()) 
            {  
               JOptionPane.showMessageDialog(this, "Invalid name.");
               return;
             }//if
             //get id from user
             int id = Integer.parseInt(JOptionPane.showInputDialog(this, "Enter Trainer ID:"));
             String specialty = JOptionPane.showInputDialog(this, "Enter Trainer Specialty:");
             if (specialty == null || specialty.trim().isEmpty()) 
             {
               JOptionPane.showMessageDialog(this, "Invalid specialty.");
               return;
              }//if
              //creat trainer obj
              Person trainer = new Trainer(name, id, specialty);
              if (test.gym.addPerson(trainer)) 
              {JOptionPane.showMessageDialog(this, "Trainer has been added successfully!");} 
              else {JOptionPane.showMessageDialog(this, "Sorry, the gym is full. Cannot add trainer.");}
            
            }//try
         catch (NumberFormatException e) 
         {JOptionPane.showMessageDialog(this, "Invalid input! ID must be a number.");} 
         catch (Exception e) 
         {JOptionPane.showMessageDialog(this, "Error occurred: " + e.getMessage());}
        }//add trainer
        
      // ===================================================
      //remove trainer
      else if (event.getSource().equals(removeTrainerButton))
      {
         try 
         {
            int id = Integer.parseInt(JOptionPane.showInputDialog(this, "Enter Trainer ID to remove:"));
            if (test.gym.deletePerson(id))
             {JOptionPane.showMessageDialog(this, "Trainer removed successfully.");} 
             else
             {JOptionPane.showMessageDialog(this, "Trainer not found.");}
          }//try
         catch (NumberFormatException e)
         {JOptionPane.showMessageDialog(this, "Invalid ID entered.");}
        }//remove
        
      // ===================================================
      //search trainer
      else if (event.getSource().equals(searchTrainerButton)) 
      {
         try 
         {
            int id = Integer.parseInt(JOptionPane.showInputDialog(this, "Enter Trainer ID to search:"));
            String str=test.gym.searchTrainer(id);
            JOptionPane.showMessageDialog(this,str);
          }//try
         catch (NumberFormatException e)
         {JOptionPane.showMessageDialog(this, "Invalid ID entered.");}
        }//search
        
      // ===================================================
      //view all Trainer
      else if (event.getSource().equals(viewTrainerButton)) 
      {
         Trainer[] list = test.gym.getTrainer();
         if (list.length == 0)
         {
            JOptionPane.showMessageDialog(this, "No trainers found.");
            return;
         }
         JTextArea textArea = new JTextArea();
         for (Trainer t : list) 
         {if (t != null) 
         {textArea.append(t.toString() + "\n======================\n");}}
         textArea.setEditable(false);
         JScrollPane scrollPane = new JScrollPane(textArea);
         scrollPane.setPreferredSize(new Dimension(400, 300));
         JOptionPane.showMessageDialog(this, scrollPane, "All Trainers", JOptionPane.INFORMATION_MESSAGE);
      }
      
      // ===================================================
      //back
      else if (event.getSource().equals(backButton)) 
      {this.setVisible(false);}
      
      // ===================================================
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

