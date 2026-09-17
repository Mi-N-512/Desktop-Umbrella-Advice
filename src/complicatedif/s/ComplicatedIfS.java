/*Contributor 26/08/20 complicated ifs
 
 */
/*Eg ask the user if it is raining,to determine whether to take an umbrealla
or not 




*/
package complicatedif.s;
import javax.swing.*;
/**
 *
 * @author Contributor
 */
public class ComplicatedIfS {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
String answer = "";
answer = JOptionPane.showInputDialog("Is it raining outside (yes/no)?");
        if(answer.equalsIgnoreCase("Yes"))
        {
            JOptionPane.showMessageDialog(null,"please take an umbrella");
        }else{      
            JOptionPane.showMessageDialog(null, "no umbrella is needed today");
        }
    
    
    
    
    }
}