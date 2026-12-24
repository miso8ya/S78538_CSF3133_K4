/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author User
 */

public class NumberNotFoundException extends Exception {

    public NumberNotFoundException() {
        super("Number not found in the array!");
    }

    public NumberNotFoundException(String message) {
        super(message);
    }
}

