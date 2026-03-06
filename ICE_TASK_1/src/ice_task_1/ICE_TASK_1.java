
package ice_task_1;
import javax.swing.JOptionPane;
//JOptionpane = pop up a standard dialog box that prompts a user
//               for a value or informs them of something



public class ICE_TASK_1 {

    
     //Start
    public static void main(String[] args) {
     
        
        JOptionPane.showMessageDialog(null, "Thank you for choosing Ceddy's Diner", "Reciept", JOptionPane.PLAIN_MESSAGE);
       //in between this while the message will contine to repeat itself period.
       String customerName = JOptionPane.showInputDialog("Please enter your name");
      //using parseInt method to convert integer to string
      int studentNumber = Integer.parseInt(JOptionPane.showInputDialog("Enter your Student Number"));
       //
       String itemOrdered = JOptionPane.showInputDialog("Item to Order:\nBurger - $7\nBurger - $10\nMeatloaf - $15");
       //
       int quantity = Integer.parseInt(JOptionPane.showInputDialog("Quantity"));
       
      
    



//add catch and fetch and loop while.
//Output
        System.out.println("------Ceddy's Diner-----");
        System.out.println("Customer: " + customerName);
        //add user input for name
        System.out.println("Student Number: " + studentNumber);
        //
        System.out.println("*********************************");
        System.out.println("Item Ordered: " + itemOrdered);
        //
        System.out.println("Quantity: " + quantity);
        System.out.println(itemOrdered);
        
    
    
    
    
    
    
    
    
    
      
    }   
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
    }
    
}
