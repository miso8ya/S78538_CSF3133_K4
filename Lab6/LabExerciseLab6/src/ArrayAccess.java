
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class ArrayAccess extends JFrame {

    private JTextField inputField;
    private JTextField retrieveValueField;
    private JTextField retrieveIndexField;
    private final JTextField outputField;

    private final JPanel inputPanel;
    private final JPanel retrievePanel;
    private final JPanel outputPanel;

    private int[] accessArray = new int[10];
    private int index = 0;

    public ArrayAccess() {

        super("Array Access");

        Container container = getContentPane();
        container.setLayout(new GridLayout(3, 1));

        // Input Panel
        inputPanel = new JPanel();
        inputPanel.add(new JLabel("Enter array elements (10):"));

        inputField = new JTextField(10);

        inputField.addActionListener((ActionEvent e) -> {
            try {
                
                int number =
                        Integer.parseInt(inputField.getText());
                
                if (index >= accessArray.length) {
                    throw new ArrayIndexOutOfBoundsException(
                            "Array is full!");
                }
                
                for (int i = 0; i < index; i++) {
                    
                    if (accessArray[i] == number) {
                        throw new DuplicateValueException(
                                "Duplicate value is not allowed!");
                    }
                }
                
                accessArray[index] = number;
                index++;
                
                JOptionPane.showMessageDialog(
                        null,
                        "Value inserted successfully!");
                
            }
            
            catch (NumberFormatException ex) {
                
                JOptionPane.showMessageDialog(
                        null,
                        "Please enter an integer value!");
                
            }
            
            catch (DuplicateValueException ex) {
                
                JOptionPane.showMessageDialog(
                        null,
                        ex.getMessage());
                
            }
            
            catch (ArrayIndexOutOfBoundsException ex) {
                
                JOptionPane.showMessageDialog(
                        null,
                        ex.getMessage());

            }
            
            inputField.setText("");
        });

        inputPanel.add(inputField);
        container.add(inputPanel);


        // Retrieve Panel
        retrievePanel = new JPanel(new GridLayout(2, 2));

        retrievePanel.add(
            new JLabel("Enter number to retrieve:"));

        retrieveValueField = new JTextField(10);

        retrieveValueField.addActionListener((ActionEvent e) -> {
            try {
                
                int number = Integer.parseInt(
                        retrieveValueField.getText());
                
                if (number <= 0) {
                    throw new NumberNotFoundException(
                            "Please enter a value greater than 0.");
                }
                
                String result = "";
                
                boolean found = false;
                
                for (int i = 0; i < index; i++) {
                    
                    if (accessArray[i] == number) {
                        
                        result += "Index: " + i + " ";
                        
                        found = true;
                    }
                }
                
                if (!found) {
                    throw new NumberNotFoundException();
                }
                
                JOptionPane.showMessageDialog(
                        null,
                        "Number found at " + result);
                
            }
            
            catch (NumberFormatException ex) {
                
                JOptionPane.showMessageDialog(
                        null,
                        "Invalid integer value!");
                
            }
            
            catch (NumberNotFoundException ex) {
                
                JOptionPane.showMessageDialog(
                        null,
                        ex.getMessage());
                
            }
            
            retrieveValueField.setText("");
        });

        retrievePanel.add(retrieveValueField);

        retrievePanel.add(
            new JLabel("Enter index to retrieve:"));

        retrieveIndexField = new JTextField(10);

        retrieveIndexField.addActionListener((ActionEvent e) -> {
            try {
                
                int arrayIndex = Integer.parseInt(
                        retrieveIndexField.getText());
                
                if (arrayIndex < 0 ||
                        arrayIndex >= index) {
                    
                    throw new ArrayIndexOutOfBoundsException(
                            "Invalid array index!");
                }
                
                JOptionPane.showMessageDialog(
                        null,
                        "Value = " + accessArray[arrayIndex]);
                
            }
            
            catch (NumberFormatException ex) {
                
                JOptionPane.showMessageDialog(
                        null,
                        "Please enter an integer index!");
                
            }
            
            catch (ArrayIndexOutOfBoundsException ex) {
                
                JOptionPane.showMessageDialog(
                        null,
                        ex.getMessage());
                
            }
            
            retrieveIndexField.setText("");
        });

        retrievePanel.add(retrieveIndexField);

        container.add(retrievePanel);


        // Output Panel
        outputPanel = new JPanel();

        outputPanel.add(new JLabel("Result:"));

        outputField = new JTextField(30);
        outputField.setEditable(false);

        outputPanel.add(outputField);

        container.add(outputPanel);

        setSize(450, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }


    public static void main(String[] args) {
    }
}


