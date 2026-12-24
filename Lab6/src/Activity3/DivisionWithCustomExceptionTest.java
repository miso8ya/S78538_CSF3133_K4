/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Activity3;

import Activity1.Division;
import javax.swing.JOptionPane;

public class DivisionWithCustomExceptionTest {

    public static void main(String[] args) {

        boolean continueLoop = true;

        while (continueLoop) {

            try {

                String dividendInput =
                    JOptionPane.showInputDialog(
                    "Enter dividend:");

                if (dividendInput == null) {
                    break;
                }

                int dividend =
                    Integer.parseInt(dividendInput);

                String divisorInput =
                    JOptionPane.showInputDialog(
                    "Enter divisor:");

                if (divisorInput == null) {
                    break;
                }

                int divisor =
                    Integer.parseInt(divisorInput);

                if (divisor == 0) {
                    throw new MyDivisionByZeroException();
                }

                Division division =
                    new Division(dividend, divisor);

                JOptionPane.showMessageDialog(
                    null, division.toString());

                continueLoop = false;

            }

            catch (NumberFormatException e) {

                JOptionPane.showMessageDialog(
                    null,
                    "Please enter integer values.",
                    "NumberFormatException",
                    JOptionPane.ERROR_MESSAGE);

            }

            catch (MyDivisionByZeroException e) {

                JOptionPane.showMessageDialog(
                    null,
                    e.getMessage(),
                    "MyDivisionByZeroException",
                    JOptionPane.ERROR_MESSAGE);

            }
        }
    }
}

