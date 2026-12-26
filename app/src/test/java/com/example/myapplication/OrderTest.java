package com.example.myapplication;

import org.junit.Test;
import static org.junit.Assert.*;

public class OrderTest {
    private static final double EPS = 0.000001;

    @Test public void basePricesForEverySize() {
        Pizza[] pizzas = {new Pepperoni(), new Hawaiian(), new Deluxe()};
        double[][] expected = {{8.99, 10.99, 12.99}, {10.99, 12.99, 14.99}, {12.99, 14.99, 16.99}};
        for (int i = 0; i < pizzas.length; i++) {
            for (Size size : Size.values()) {
                pizzas[i].size = size;
                assertEquals(expected[i][size.ordinal()], pizzas[i].price(), EPS);
            }
        }
    }

    @Test public void extrasChangePrice() {
        Pizza pizza = PizzaMaker.createPizza("Hawaiian");
        pizza.addToppings(Topping.GreenPepper);
        assertEquals(12.48, pizza.price(), EPS);
        pizza.removeToppings(Topping.GreenPepper);
        assertEquals(10.99, pizza.price(), EPS);
    }

    @Test public void totalReflectsEditsWithoutRefreshingSubtotal() {
        Order cart = new Order("5550101234");
        cart.addToOrder(new Pepperoni());
        assertEquals(8.99 * 1.06625, cart.getTotal(), EPS);
        cart.addToOrder(new Hawaiian());
        assertEquals(19.98 * 0.06625, cart.getSalesTax(), EPS);
        cart.removePizza(1);
        assertEquals(8.99 * 1.06625, cart.getTotal(), EPS);
        cart.removePizza(0);
        assertEquals(0, cart.getTotal(), EPS);
    }

    @Test public void removeOnlySelectedCustomPizza() {
        Order cart = new Order("5550101234");
        Pizza extra = new Deluxe();
        extra.addToppings(Topping.BlackOlives);
        cart.addToOrder(new Deluxe());
        cart.addToOrder(extra);
        cart.removePizza(0);
        assertEquals(1, cart.getSize());
        assertTrue(cart.getPizza(0).contains("BlackOlives"));
        assertEquals(14.48, cart.getSubTotal(), EPS);
    }

    @Test public void placementAndCancellation() {
        StoresOrders store = new StoresOrders();
        Order first = new Order("5550101234");
        assertFalse(store.add(first));
        first.addToOrder(new Deluxe());
        assertTrue(store.add(first));
        assertEquals(12.99 * 1.06625, store.getPrice(0), EPS);
        Order duplicate = new Order(first.getPNumber());
        duplicate.addToOrder(new Hawaiian());
        assertFalse(store.add(duplicate));
        store.remove(0);
        assertFalse(store.containsNumber(first.getPNumber()));
        assertTrue(store.add(duplicate));
    }
}
