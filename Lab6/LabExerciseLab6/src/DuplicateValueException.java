/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author User
 */

public class DuplicateValueException extends Exception {

    public DuplicateValueException() {
        super("Duplicate value is not allowed!");
    }

    public DuplicateValueException(String message) {
        super(message);
    }
}

