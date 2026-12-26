package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;
/**
 * Main activity class for activity_main.xml
 * @author Henry Lin, Andy Li

 */
public class MainActivity extends AppCompatActivity{
    private EditText pNum;

    public static final String EXTRA_MESSAGE = "com.example.android.myApplication.extra.message";
    private static final int DELUXE_TYPE = 1;
    private static final int HAWAIIAN_TYPE = 2;
    private static final int PEPPERONI_TYPE = 3;

    private int buttonClicked = -1;
    protected static Order order = new Order();
    protected static StoresOrders allOrders = new StoresOrders();

    /**
     * Creates a bundle that will store the phone numbers and the orders attached to it
     * @param savedInstanceState
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        pNum = findViewById(R.id.editTextPhone);

    }

    /**
     * stores button that was clicked
     * @param view
     */
    public void pepperoni(View view){
        buttonClicked = PEPPERONI_TYPE;
        goToSecondActivity();
    }
    /**
     * stores button that was clicked
     * @param view
     */
    public void hawaiian(View view){
        buttonClicked = HAWAIIAN_TYPE;
        goToSecondActivity();
    }
    /**
     * stores button that was clicked
     * @param view
     */
    public void deluxe(View view){
        buttonClicked = DELUXE_TYPE;
        goToSecondActivity();
    }

    /**
     * Determines if phone num ber was entered
     * will return a Toast display to indicate if it was not entered
     */
    private void goToSecondActivity(){
        if (!prepareOrder()) return;
        Intent intent = new Intent(this, PizzaActivity.class);
        intent.putExtra(EXTRA_MESSAGE, Integer.toString(buttonClicked));
        startActivity(intent);
    }

    /**
     * opens the store Orders
     * @param view
     */
    public void storesOrders(View view) {
        Intent intent = new Intent(this, StoreActivity.class);
        startActivity(intent);
    }

    /**
     * opens the view Orders
     * @param view
     */
    public void launchViewOrders(View view) {
        if (prepareOrder()) startActivity(new Intent(this, ViewActivity.class));
    }

    private boolean prepareOrder() {
        String number = pNum.getText().toString();
        if (!number.matches("[0-9]{10}")) {
            Toast.makeText(this, "Enter a 10-digit phone number.", Toast.LENGTH_SHORT).show();
            return false;
        }
        if (allOrders.containsNumber(number)) {
            Toast.makeText(this, "This number already has an order.", Toast.LENGTH_SHORT).show();
            return false;
        }
        if (!number.equals(order.getPNumber())) {
            if (order.getSize() > 0) {
                pNum.setText(order.getPNumber());
                Toast.makeText(this, "Place or empty the current order before changing numbers.", Toast.LENGTH_LONG).show();
                return false;
            }
            order = new Order(number);
        }
        return true;
    }
}
