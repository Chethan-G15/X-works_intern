class DunzoRunner {
    public static void main(String[] args) {

        // WITHOUT QUANTITY

        double bread = Dunzo.foodOrder("Bread Loaf");
        System.out.println("Your order is accepted and price is " + bread);

        double milk = Dunzo.foodOrder("Milk 1L");
        System.out.println("Your order is accepted and price is " + milk);

        double eggs = Dunzo.foodOrder("Eggs Pack");
        System.out.println("Your order is accepted and price is " + eggs);

        double banana = Dunzo.foodOrder("Banana Dozen");
        System.out.println("Your order is accepted and price is " + banana);

        double apple = Dunzo.foodOrder("Apple 1Kg");
        System.out.println("Your order is accepted and price is " + apple);

        double tomato = Dunzo.foodOrder("Tomato 1Kg");
        System.out.println("Your order is accepted and price is " + tomato);

        double potato = Dunzo.foodOrder("Potato 1Kg");
        System.out.println("Your order is accepted and price is " + potato);

        double onion = Dunzo.foodOrder("Onion 1Kg");
        System.out.println("Your order is accepted and price is " + onion);

        double oil = Dunzo.foodOrder("Cooking Oil 1L");
        System.out.println("Your order is accepted and price is " + oil);

        double rice = Dunzo.foodOrder("Rice 5Kg");
        System.out.println("Your order is accepted and price is " + rice);

        double flour = Dunzo.foodOrder("Wheat Flour 5Kg");
        System.out.println("Your order is accepted and price is " + flour);

        double sugar = Dunzo.foodOrder("Sugar 1Kg");
        System.out.println("Your order is accepted and price is " + sugar);

        double salt = Dunzo.foodOrder("Salt Packet");
        System.out.println("Your order is accepted and price is " + salt);

        double tea = Dunzo.foodOrder("Tea Powder 250g");
        System.out.println("Your order is accepted and price is " + tea);

        double coffee = Dunzo.foodOrder("Coffee Powder 200g");
        System.out.println("Your order is accepted and price is " + coffee);

        double biscuit = Dunzo.foodOrder("Biscuits Pack");
        System.out.println("Your order is accepted and price is " + biscuit);

        double maggi = Dunzo.foodOrder("Maggi Noodles");
        System.out.println("Your order is accepted and price is " + maggi);

        double drink = Dunzo.foodOrder("Soft Drink 2L");
        System.out.println("Your order is accepted and price is " + drink);

        double icecream = Dunzo.foodOrder("Ice Cream Family Pack");
        System.out.println("Your order is accepted and price is " + icecream);

        double chocolate = Dunzo.foodOrder("Chocolate Bar");
        System.out.println("Your order is accepted and price is " + chocolate);


        // WITH QUANTITY = 2

        double bread1 = Dunzo.foodOrder("Bread Loaf", 2);
        System.out.println("Your order is accepted and price is " + bread1);

        double milk1 = Dunzo.foodOrder("Milk 1L", 2);
        System.out.println("Your order is accepted and price is " + milk1);

        double eggs1 = Dunzo.foodOrder("Eggs Pack", 2);
        System.out.println("Your order is accepted and price is " + eggs1);

        double banana1 = Dunzo.foodOrder("Banana Dozen", 2);
        System.out.println("Your order is accepted and price is " + banana1);

        double apple1 = Dunzo.foodOrder("Apple 1Kg", 2);
        System.out.println("Your order is accepted and price is " + apple1);

        double tomato1 = Dunzo.foodOrder("Tomato 1Kg", 2);
        System.out.println("Your order is accepted and price is " + tomato1);

        double potato1 = Dunzo.foodOrder("Potato 1Kg", 2);
        System.out.println("Your order is accepted and price is " + potato1);

        double onion1 = Dunzo.foodOrder("Onion 1Kg", 2);
        System.out.println("Your order is accepted and price is " + onion1);

        double oil1 = Dunzo.foodOrder("Cooking Oil 1L", 2);
        System.out.println("Your order is accepted and price is " + oil1);

        double rice1 = Dunzo.foodOrder("Rice 5Kg", 2);
        System.out.println("Your order is accepted and price is " + rice1);

        double flour1 = Dunzo.foodOrder("Wheat Flour 5Kg", 2);
        System.out.println("Your order is accepted and price is " + flour1);

        double sugar1 = Dunzo.foodOrder("Sugar 1Kg", 2);
        System.out.println("Your order is accepted and price is " + sugar1);

        double salt1 = Dunzo.foodOrder("Salt Packet", 2);
        System.out.println("Your order is accepted and price is " + salt1);

        double tea1 = Dunzo.foodOrder("Tea Powder 250g", 2);
        System.out.println("Your order is accepted and price is " + tea1);

        double coffee1 = Dunzo.foodOrder("Coffee Powder 200g", 2);
        System.out.println("Your order is accepted and price is " + coffee1);

        double biscuit1 = Dunzo.foodOrder("Biscuits Pack", 2);
        System.out.println("Your order is accepted and price is " + biscuit1);

        double maggi1 = Dunzo.foodOrder("Maggi Noodles", 2);
        System.out.println("Your order is accepted and price is " + maggi1);

        double drink1 = Dunzo.foodOrder("Soft Drink 2L", 2);
        System.out.println("Your order is accepted and price is " + drink1);

        double icecream1 = Dunzo.foodOrder("Ice Cream Family Pack", 2);
        System.out.println("Your order is accepted and price is " + icecream1);

        double chocolate1 = Dunzo.foodOrder("Chocolate Bar", 2);
        System.out.println("Your order is accepted and price is " + chocolate1);
    }
}