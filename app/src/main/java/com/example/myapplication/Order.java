package com.example.myapplication;

import java.util.ArrayList;
import java.text.DecimalFormat;
import java.io.Serializable;


/**
 * Order class that stores the phone number, price,
 * and array list of all the pizzas.
 * @author Henry Lin, Andy Li
 */
public class Order implements Serializable{
    private String pNumber;
    private ArrayList<Pizza> pizzas = new ArrayList<>();

    private static final double SALES_TAX = .06625;
    private static final int DELUXE_TYPE = 1;
    private static final int HAWAIIAN_TYPE = 2;
    public static final DecimalFormat FORMAT = new DecimalFormat( "#0.00" );

    /**
     * default constructor
     */
    public Order(){
    }

    /**
     * Constructor when given a phone number
     * @param pNumber
     */
    public Order(String pNumber) {
        this.pNumber = pNumber;
    }

    /**
     * check the phone number to see if it exists.
     * @return whether the phone number was initialized
     */
    public boolean checkNumber(){
        if (pNumber == null){
            return false;
        } return true;
    }

    /**
     * returns the phone number
     * @return the phone number
     */
    public String getPNumber() {
        return pNumber;
    }

    /**
     * adds a pizza to the order
     * @param pizza
     */
    public void addToOrder(Pizza pizza) {
        pizzas.add(pizza);
    }

    /**
     * finds the subtotal of the order
     * @return the subtotal
     */
    public double getSubTotal(){
        double subTotal = 0;
        for (int i = 0; i < pizzas.size(); i++){
            subTotal += pizzas.get(i).price();
        }
        return subTotal;
    }

    /**
     * finds the sales tax
     * @return the sales tax
     */
    public double getSalesTax(){
        return getSubTotal() * SALES_TAX;
    }

    /**
     * finds the total price (subtotal + tax)
     * @return the total price
     */
    public double getTotal(){
        return getSubTotal() + getSalesTax();
    }

    /**
     * finds the amount of pizzas in the order
     * @return the amount of pizzas
     */
    public int getSize() {
        return pizzas.size();
    }

    /**
     * finds the pizza string format for a specific pizza
     * @param index
     * @return a pizza in string format
     */
    public String getPizza(int index){
        String string = new String();
        if(pizzas.get(index).checkType() == DELUXE_TYPE) {
            string = "Deluxe pizza, ";
        } else if(pizzas.get(index).checkType() == HAWAIIAN_TYPE) {
            string = "Hawaiian pizza, ";
        } else{
            string = "Pepperoni pizza, ";
        }
        string = string.concat(pizzas.get(index).getToppings());
        string = string.concat(pizzas.get(index).getSize());
        string = string.concat(FORMAT.format(pizzas.get(index).price()));
        return string;
    }

    public void removePizza(int index) {
        pizzas.remove(index);
    }
}
