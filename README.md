# RU's Dominos

A Java Android app for taking pizza orders at a store. A staff member enters a
customer's phone number, builds a cart, reviews tax and totals, and places the
order. Store staff can then look up or cancel the order by phone number.

This is a local demo. It does not send orders to a restaurant or process
payments. Orders live in memory and disappear when Android ends the app
process. Use fictional phone numbers for testing.

## Take a sample order

1. Enter `2025550142` on the home screen. Use ten digits without punctuation.
2. Tap **Hawaiian**, choose **small**, and tap **Green Pepper** to add it.
   The price should change from $10.99 to $12.48.
3. Tap **Add to Order** once. Use Android Back to return home. You can add
   another pizza under the same number.
4. Tap **View Order**. With just the customized Hawaiian, expect a $12.48
   subtotal, $0.83 tax and a $13.31 total. To remove an item, select its row
   and tap **Remove Pizza**.
5. Tap **Place Order** with at least one pizza in the cart. Open **Store Orders**
   and select the phone number to review the order. **Remove Order** cancels it
   and frees the number for another order.

Only one cart is active at a time. Place it or remove its pizzas before
switching customers. A number can have only one placed order at a time.

## Menu and pricing

| Pizza | Included toppings | Small | Medium | Large |
| --- | --- | ---: | ---: | ---: |
| Pepperoni | Pepperoni | $8.99 | $10.99 | $12.99 |
| Hawaiian | Pineapple, ham | $10.99 | $12.99 | $14.99 |
| Deluxe | Sausage, onion, pepperoni, mushroom, green pepper | $12.99 | $14.99 | $16.99 |

Included toppings stay on the pizza. Each extra costs $1.49. The limit is
seven toppings **including** the base toppings. Tap an extra in the added
list to remove it. The app applies 6.625% sales tax to the subtotal and
displays amounts to two decimal places.

## Build and run

Open the repository root in Android Studio. Set the Gradle JDK to **11**,
install Android SDK Platform **31** and Build Tools **30.0.2**, and sync the
project. The wrapper uses Gradle 7.0.2 with Android Gradle Plugin 7.0.3.
The Java source level is 8. Select the **app** configuration and run on an
emulator or device with Android 5.0 (API 21) or later.

For command-line builds, point `JAVA_HOME` at JDK 11 and set `ANDROID_SDK_ROOT`
or configure `sdk.dir` in an untracked root `local.properties` file.
The first build needs network access for dependencies.

From the repository root in PowerShell, run

```powershell
.\gradlew.bat assembleDebug
.\gradlew.bat testDebugUnitTest lintDebug
# With an emulator running or a device connected
.\gradlew.bat connectedDebugAndroidTest
```

On Linux or macOS use `sh gradlew` in place of `.\gradlew.bat`.
The debug APK is written to `app/build/outputs/apk/debug/app-debug.apk`.

## Code and tests

The [Java sources](app/src/main/java/com/example/myapplication) and
[screen layouts](app/src/main/res/layout) follow the ordering flow.

| Screen | Responsibility |
| --- | --- |
| MainActivity | Validate the phone number and open a cart or store orders |
| PizzaActivity | Choose size and toppings and preview the price |
| ViewActivity | Review the cart, remove a pizza and place the order |
| StoreActivity | Look up and remove placed orders |

`PizzaMaker` creates the three pizza types. Each type defines its base
prices and toppings. `Order` calculates cart totals. `StoresOrders` holds
placed orders and checks phone number uniqueness.

[OrderTest](app/src/test/java/com/example/myapplication/OrderTest.java) covers
pricing, tax, cart edits, duplicate orders and cancellation. The existing
instrumented test checks the application package only. Use the sample order
above to check the screens manually. Also try a short phone number, an
eighth topping, an empty order and a second order for a number already in use.
Each should be rejected.
