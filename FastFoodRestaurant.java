import java.util.Scanner;

public class FastFoodRestaurant {
    public static void main(String[] args) {
        String[] foodNames = {"Smoked Beef Pizza", "Pepperoni Pizza", "Chicken Pizza", "Beef Spaghetti", "Cheese Burger", "Beef Burger", "Chicken Burger"};
        int[] foodPrices = {40000, 35000, 38000, 50000, 30000, 40000, 35000};

        String[] drinkNames = {"Coke", "Pepsi", "Sprite", "Lemonade", "Jasmine Tea", "Mineral Water"};
        int[] drinkPrices = {15000, 16000, 14500, 12000, 10000, 10000};

        String[][] specialPizzas = {
            {"Special Chicken Pizza", "Chicken", "Mushroom", "Green Peppers", "Onions"},
            {"Special Pepperoni Pizza", "Pepperoni", "Sausage", "Black Olives", "Green Peppers"},
            {"Special Veggie Pizza", "Tomatoes", "Mushrooms", "Onions", "Black Olives"}
        };
        int[] specialPizzaPrices = {45000, 45000, 40000};

        String[][] customPizzas = {
            {"Custom Beef Pizza", "Beef", "Bacon", "Onions", "Tomatoes"},
            {"Custom Seafood Pizza", "Shrimp", "Calamari", "Mussels", "Bell Peppers"},
            {"Custom Margherita Pizza", "Tomatoes", "Fresh Basil", "Mozzarella", "Olive Oil"}
        };
        int[] customPizzaPrices = {45000, 50000, 40000};

        String[] sizeNames = {"Small", "Medium", "Large"};
        int[] sizePrices = {0, 30000, 60000};

        String[][] giftOptions = {
            {"Voucher", "Discount 20%", "Free Drink", "Free Appetizer"},
            {"Merchandise", "Tote Bag", "Ceramic Glass", "Music Album"}
        };

        Scanner scanner = new Scanner(System.in);
        long orderTotal;
        long grandTotal = 0;
        long giftProgress = 0;
        boolean isOrdering = true;

        System.out.println("Welcome to Fast Food Restaurant!");

        while (isOrdering) {
            orderTotal = 0;

            System.out.println("What would you like to order?\n1. Food\n2. Drink\n3. Special/Custom Pizza");
            while (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Please enter a number: ");
                scanner.next();
            }

            int category = scanner.nextInt();
            while (category < 1 || category > 3) {
                System.out.println("Invalid choice. Please enter 1, 2, or 3: ");
                while (!scanner.hasNextInt()) {
                    System.out.println("Invalid input. Please enter a number: ");
                    scanner.next();
                }
                category = scanner.nextInt();
            }

            if (category == 1) {
                int addMore = 1;

                while (addMore == 1) {
                    int i = 0;
                    
                    System.out.println("Here are the available foods: ");
                    while (i < foodNames.length) {
                        System.out.println((i + 1) + ". " + foodNames[i] + " -- " + foodPrices[i]);
                        i++;
                    }

                    System.out.println("Please select your food:");
                    while (!scanner.hasNextInt()) {
                        System.out.println("Invalid input. Please enter a number: ");
                        scanner.next();
                    }

                    int foodChoice = scanner.nextInt();
                    while (foodChoice < 1 || foodChoice > foodNames.length) {
                        System.out.println("Invalid choice. Please select an available food: ");
                        while (!scanner.hasNextInt()) {
                            System.out.println("Invalid input. Please enter a number: ");
                            scanner.next();
                        }
                        foodChoice = scanner.nextInt();
                    }

                    long unitPrice = foodPrices[foodChoice - 1];
                    if (foodChoice <= 3) {
                        int s = 0;
                        
                        System.out.println("Please select the size of your food: ");
                        while (s < sizeNames.length) {
                            System.out.println((s + 1) + ". " + sizeNames[s] + " -- additional " + sizePrices[s]);
                            s++;
                        }

                        while (!scanner.hasNextInt()) {
                            System.out.println("Invalid input. Please enter a number: ");
                            scanner.next();
                        }

                        int sizeChoice = scanner.nextInt();
                        while (sizeChoice < 1 || sizeChoice > sizeNames.length) {
                            System.out.println("Invalid size. Please choose 1-" + sizeNames.length + ": ");
                            while (!scanner.hasNextInt()) {
                                System.out.println("Invalid input. Please enter a number: ");
                                scanner.next();
                            }
                            sizeChoice = scanner.nextInt();
                        }
                        unitPrice += sizePrices[sizeChoice - 1];
                    }

                    System.out.println("How many do you want?");
                    while (!scanner.hasNextInt()) {
                        System.out.println("Invalid quantity. Please enter a whole number: ");
                        scanner.next();
                    }

                    int quantity = scanner.nextInt();
                    while (quantity <= 0) {
                        System.out.println("Quantity must be greater than 0. Try again: ");
                        while (!scanner.hasNextInt()) {
                            System.out.println("Invalid quantity. Please enter a whole number: ");
                            scanner.next();
                        }
                        quantity = scanner.nextInt();
                    }

                    orderTotal += unitPrice * quantity;
                    System.out.println("You have selected " + quantity + " " + foodNames[foodChoice - 1]);

                    System.out.println("Do you want to add more food?\n1. Yes\n0. No");
                    while (!scanner.hasNextInt()) {
                        System.out.println("Invalid input. Please enter 1 or 0: ");
                        scanner.next();
                    }

                    addMore = scanner.nextInt();
                    while (addMore != 0 && addMore != 1) {
                        System.out.println("Invalid choice. Please enter 1 or 0: ");
                        while (!scanner.hasNextInt()) {
                            System.out.println("Invalid input. Please enter 1 or 0: ");
                            scanner.next();
                        }
                        addMore = scanner.nextInt();
                    }
                }
            } else if (category == 2) {
                int addMore = 1;

                while (addMore == 1) {
                    int i = 0;
                    
                    System.out.println("Here are the available drinks:");
                    while (i < drinkNames.length) {
                        System.out.println((i + 1) + ". " + drinkNames[i] + " -- " + drinkPrices[i]);
                        i++;
                    }

                    System.out.println("Please select your drink: ");
                    while (!scanner.hasNextInt()) {
                        System.out.println("Invalid input. Please enter a number: ");
                        scanner.next();
                    }

                    int drinkChoice = scanner.nextInt();
                    while (drinkChoice < 1 || drinkChoice > drinkNames.length) {
                        System.out.println("Invalid choice. Please select an available drink: ");
                        while (!scanner.hasNextInt()) {
                            System.out.println("Invalid input. Please enter a number: ");
                            scanner.next();
                        }
                        drinkChoice = scanner.nextInt();
                    }

                    System.out.println("How many do you want?");
                    while (!scanner.hasNextInt()) {
                        System.out.println("Invalid quantity. Please enter a whole number: ");
                        scanner.next();
                    }

                    int quantity = scanner.nextInt();
                    while (quantity <= 0) {
                        System.out.println("Quantity must be greater than 0. Try again: ");
                        while (!scanner.hasNextInt()) {
                            System.out.println("Invalid quantity. Please enter a whole number: ");
                            scanner.next();
                        }
                        quantity = scanner.nextInt();
                    }

                    orderTotal += (long) drinkPrices[drinkChoice - 1] * quantity;
                    System.out.println("You have selected " + quantity + " " + drinkNames[drinkChoice - 1]);

                    System.out.println("Do you want to add more drink?\n1. Yes\n0. No");
                    while (!scanner.hasNextInt()) {
                        System.out.println("Invalid input. Please enter 1 or 0: ");
                        scanner.next();
                    }

                    addMore = scanner.nextInt();
                    while (addMore != 0 && addMore != 1) {
                        System.out.println("Invalid choice. Please enter 1 or 0: ");
                        while (!scanner.hasNextInt()) {
                            System.out.println("Invalid input. Please enter 1 or 0: ");
                            scanner.next();
                        }
                        addMore = scanner.nextInt();
                    }
                }
            } else {
                int addMore = 1;

                while (addMore == 1) {
                    System.out.println("What pizza do you want to order?\n1. Special Pizza\n2. Custom Pizza");
                    while (!scanner.hasNextInt()) {
                        System.out.println("Invalid input. Please enter 1 or 2: ");
                        scanner.next();
                    }

                    int pizzaGroup = scanner.nextInt();
                    while (pizzaGroup != 1 && pizzaGroup != 2) {
                        System.out.println("Invalid choice. Please enter 1 or 2: ");
                        while (!scanner.hasNextInt()) {
                            System.out.println("Invalid input. Please enter 1 or 2: ");
                            scanner.next();
                        }
                        pizzaGroup = scanner.nextInt();
                    }

                    String[][] pizzas;
                    int[] pizzaPrices;
                    if (pizzaGroup == 1) {
                        pizzas = specialPizzas;
                        pizzaPrices = specialPizzaPrices;
                    } else {
                        pizzas = customPizzas;
                        pizzaPrices = customPizzaPrices;
                    }

                    int i = 0;
                    while (i < pizzas.length) {
                        System.out.println((i + 1) + ". " + pizzas[i][0] + " -- " + pizzaPrices[i]);
                        i++;
                    }

                    System.out.println("Please select your pizza: ");
                    while (!scanner.hasNextInt()) {
                        System.out.println("Invalid input. Please enter a number: ");
                        scanner.next();
                    }

                    int pizzaChoice = scanner.nextInt();
                    while (pizzaChoice < 1 || pizzaChoice > pizzas.length) {
                        System.out.println("Invalid choice. Please select an available pizza: ");
                        while (!scanner.hasNextInt()) {
                            System.out.println("Invalid input. Please enter a number: ");
                            scanner.next();
                        }
                        pizzaChoice = scanner.nextInt();
                    }

                    String pizzaName = pizzas[pizzaChoice - 1][0];
                    long unitPrice = pizzaPrices[pizzaChoice - 1];
                    
                    System.out.println("Please select the size of your pizza: ");
                    int s = 0;
                    while (s < sizeNames.length) {
                        System.out.println((s + 1) + ". " + sizeNames[s] + " -- additional " + sizePrices[s]);
                        s++;
                    }

                    while (!scanner.hasNextInt()) {
                        System.out.println("Invalid input. Please enter a number: ");
                        scanner.next();
                    }

                    int sizeChoice = scanner.nextInt();
                    while (sizeChoice < 1 || sizeChoice > sizeNames.length) {
                        System.out.println("Invalid size. Please choose 1-" + sizeNames.length + ": ");
                        while (!scanner.hasNextInt()) {
                            System.out.println("Invalid input. Please enter a number: ");
                            scanner.next();
                        }
                        sizeChoice = scanner.nextInt();
                    }
                    unitPrice += sizePrices[sizeChoice - 1];

                    System.out.println("Available toppings for " + pizzaName + ": ");
                    int t = 1;
                    while (t < pizzas[pizzaChoice - 1].length) {
                        System.out.println(t + ". " + pizzas[pizzaChoice - 1][t]);
                        t++;
                    }

                    System.out.println("Please select your extra topping: ");
                    while (!scanner.hasNextInt()) {
                        System.out.println("Invalid input. Please enter a number: ");
                        scanner.next();
                    }

                    int toppingChoice = scanner.nextInt();
                    while (toppingChoice < 1 || toppingChoice >= pizzas[pizzaChoice - 1].length) {
                        System.out.println("Invalid topping. Please choose an available topping: ");
                        while (!scanner.hasNextInt()) {
                            System.out.println("Invalid input. Please enter a number: ");
                            scanner.next();
                        }
                        toppingChoice = scanner.nextInt();
                    }

                    System.out.println("You have selected extra " + pizzas[pizzaChoice - 1][toppingChoice] + " for your " + pizzaName);
                    System.out.println("How many pizzas do you want?");
                    while (!scanner.hasNextInt()) {
                        System.out.println("Invalid quantity. Please enter a whole number: ");
                        scanner.next();
                    }

                    int quantity = scanner.nextInt();
                    while (quantity <= 0) {
                        System.out.println("Quantity must be greater than 0. Try again: ");
                        while (!scanner.hasNextInt()) {
                            System.out.println("Invalid quantity. Please enter a whole number: ");
                            scanner.next();
                        }
                        quantity = scanner.nextInt();
                    }

                    orderTotal += unitPrice * quantity;
                    System.out.println("You have selected " + quantity + " " + pizzaName);

                    System.out.println("Do you want to add more pizza?\n1. Yes\n0. No");
                    while (!scanner.hasNextInt()) {
                        System.out.println("Invalid input. Please enter 1 or 0: ");
                        scanner.next();
                    }

                    addMore = scanner.nextInt();
                    while (addMore != 0 && addMore != 1) {
                        System.out.println("Invalid choice. Please enter 1 or 0: ");
                        while (!scanner.hasNextInt()) {
                            System.out.println("Invalid input. Please enter 1 or 0: ");
                            scanner.next();
                        }
                        addMore = scanner.nextInt();
                    }
                }
            }

            if (Long.MAX_VALUE - grandTotal < orderTotal || Long.MAX_VALUE - giftProgress < orderTotal) {
                System.out.println("Transaction total is too large. Cannot continue.");
                scanner.close();
                return;
            }

            grandTotal += orderTotal;
            giftProgress += orderTotal;
            System.out.println("Total for this order: " + orderTotal);
            System.out.println("Total so far: " + grandTotal);

            if (giftProgress >= 250000) {
                long giftCount = giftProgress / 250000;
                System.out.println("Congratulations! You qualify for " + giftCount + " gift(s)");

                long g = 0;
                while (g < giftCount) {
                    int c = 0;
                    
                    System.out.println("Choose gift category " + (g + 1) + ":");
                    while (c < giftOptions.length) {
                        System.out.println((c + 1) + ". " + giftOptions[c][0]);
                        c++;
                    }

                    while (!scanner.hasNextInt()) {
                        System.out.println("Invalid input. Please enter a number: ");
                        scanner.next();
                    }
                    
                    int giftCategory = scanner.nextInt();
                    while (giftCategory < 1 || giftCategory > giftOptions.length) {
                        System.out.println("Invalid category. Please choose an available category: ");
                        while (!scanner.hasNextInt()) {
                            System.out.println("Invalid input. Please enter a number: ");
                            scanner.next();
                        }
                        giftCategory = scanner.nextInt();
                    }

                    System.out.println("Choose a specific gift: ");
                    int o = 1;
                    while (o < giftOptions[giftCategory - 1].length) {
                        System.out.println(o + ". " + giftOptions[giftCategory - 1][o]);
                        o++;
                    }

                    while (!scanner.hasNextInt()) {
                        System.out.println("Invalid input. Please enter a number: ");
                        scanner.next();
                    }

                    int giftChoice = scanner.nextInt();
                    while (giftChoice < 1 || giftChoice >= giftOptions[giftCategory - 1].length) {
                        System.out.println("Invalid gift. Please choose an available gift: ");
                        while (!scanner.hasNextInt()) {
                            System.out.println("Invalid input. Please enter a number: ");
                            scanner.next();
                        }
                        giftChoice = scanner.nextInt();
                    }

                    System.out.println("You have chosen: " + giftOptions[giftCategory - 1][giftChoice]);
                    giftProgress -= 250000;
                    g++;
                }
            }

            System.out.println("Do you want to order again?\n1. Yes\n0. No");
            while (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Please enter 1 or 0: ");
                scanner.next();
            }

            int orderAgain = scanner.nextInt();
            while (orderAgain != 0 && orderAgain != 1) {
                System.out.println("Invalid choice. Please enter 1 or 0: ");
                while (!scanner.hasNextInt()) {
                    System.out.println("Invalid input. Please enter 1 or 0: ");
                    scanner.next();
                }
                orderAgain = scanner.nextInt();
            }

            if (orderAgain == 0) {
                isOrdering = false;
            }
        }

        System.out.println("Total amount to be paid: " + grandTotal);
        System.out.println("Please enter the amount you want to pay: ");
        while (!scanner.hasNextLong()) {
            System.out.println("Invalid payment. Please enter a valid whole-number amount: ");
            scanner.next();
        }

        long amountPaid = scanner.nextLong();
        while (amountPaid < grandTotal) {
            System.out.println("Insufficient amount. Please enter at least " + grandTotal + ":");
            while (!scanner.hasNextLong()) {
                System.out.println("Invalid payment. Please enter a valid whole-number amount: ");
                scanner.next();
            }
            amountPaid = scanner.nextLong();
        }

        long balance = amountPaid - grandTotal;
        System.out.println("Balance: " + balance);
        System.out.println("Thank you for coming! Have a great day!");

        scanner.close();
    }
}