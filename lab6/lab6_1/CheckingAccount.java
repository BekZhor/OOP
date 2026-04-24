/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package lab6.lab6_1;

/**
 *
 * @author hans
 */
public class CheckingAccount extends Account  {

    

    CheckingAccount(double d) {
         super(d);
    }

    @Override
    public String toString(){
        return "CheckingAccount:" + super.toString();
    }

    @Override
    public boolean withdraw(double amount) {
        if(amount <= balance) {
                balance -= amount;
                return true;
            } else {
                return false;
            }
    }
    
}
