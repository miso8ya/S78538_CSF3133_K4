/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Activity1;

import javax.swing.JOptionPane;

public class DivisionTest {

    public static void main(String[] args) {

        String input1 = JOptionPane.showInputDialog(
                "Enter the dividend:");

        String input2 = JOptionPane.showInputDialog(
                "Enter the divisor:");

        int dividend = Integer.parseInt(input1);
        int divisor = Integer.parseInt(input2);

        Division division = new Division(dividend, divisor);

        JOptionPane.showMessageDialog(
                null, division.toString());
    }
}

