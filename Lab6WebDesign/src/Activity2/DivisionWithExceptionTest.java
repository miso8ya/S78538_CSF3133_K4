/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Activity2;

import Activity1.Division;
import javax.swing.JOptionPane;

public class DivisionWithExceptionTest {

    public static void main(String[] args) {

        boolean continueLoop = true;

        Division division = new Division();

        while (continueLoop) {

            try {

                String dividendInput =
                    JOptionPane.showInputDialog(
                    "Enter dividend:");

                if (dividendInput == null) {
                    break;
                }

                division.setDividend(
                    Integer.parseInt(dividendInput));

                String divisorInput =
                    JOptionPane.showInputDialog(
                    "Enter divisor:");

                if (divisorInput == null) {
                    break;
                }

                division.setDivisor(
                    Integer.parseInt(divisorInput));

                JOptionPane.showMessageDialog(
                    null, division.toString());

                continueLoop = false;

            }

            catch (NumberFormatException e) {

                JOptionPane.showMessageDialog(
                    null,
                    "Invalid input! Please enter integers.",
                    "NumberFormatException",
                    JOptionPane.ERROR_MESSAGE);

            }

            catch (ArithmeticException e) {

                JOptionPane.showMessageDialog(
                    null,
                    e.toString(),
                    "ArithmeticException",
                    JOptionPane.ERROR_MESSAGE);

            }
        }
    }
}
