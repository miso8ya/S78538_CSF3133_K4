/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Activity1;

public class Division {

    private int dividend;
    private int divisor;

    public Division() {
        dividend = 0;
        divisor = 1;
    }

    public Division(int dividend, int divisor) {
        this.dividend = dividend;
        this.divisor = divisor;
    }

    public void setDividend(int dividend) {
        this.dividend = dividend;
    }

    public void setDivisor(int divisor) {
        this.divisor = divisor;
    }

    public int getDividend() {
        return dividend;
    }

    public int getDivisor() {
        return divisor;
    }

    public int calculateQuotient() {
        return dividend / divisor;
    }

    public String toString() {
        return "Dividend = " + dividend +
               "\nDivisor = " + divisor +
               "\nQuotient = " + calculateQuotient();
    }
}


