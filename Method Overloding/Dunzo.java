class Dunzo {

    static double foodOrder(String foodName){
        double price = 0.0;

        if(foodName.equals("Bread Loaf")){
            price = 45.0;
        }
        else if(foodName.equals("Milk 1L")){
            price = 60.0;
        }
        else if(foodName.equals("Eggs Pack")){
            price = 75.0;
        }
        else if(foodName.equals("Banana Dozen")){
            price = 55.0;
        }
        else if(foodName.equals("Apple 1Kg")){
            price = 180.0;
        }
        else if(foodName.equals("Tomato 1Kg")){
            price = 40.0;
        }
        else if(foodName.equals("Potato 1Kg")){
            price = 35.0;
        }
        else if(foodName.equals("Onion 1Kg")){
            price = 50.0;
        }
        else if(foodName.equals("Cooking Oil 1L")){
            price = 150.0;
        }
        else if(foodName.equals("Rice 5Kg")){
            price = 320.0;
        }
        else if(foodName.equals("Wheat Flour 5Kg")){
            price = 260.0;
        }
        else if(foodName.equals("Sugar 1Kg")){
            price = 45.0;
        }
        else if(foodName.equals("Salt Packet")){
            price = 20.0;
        }
        else if(foodName.equals("Tea Powder 250g")){
            price = 120.0;
        }
        else if(foodName.equals("Coffee Powder 200g")){
            price = 140.0;
        }
        else if(foodName.equals("Biscuits Pack")){
            price = 30.0;
        }
        else if(foodName.equals("Maggi Noodles")){
            price = 25.0;
        }
        else if(foodName.equals("Soft Drink 2L")){
            price = 95.0;
        }
        else if(foodName.equals("Ice Cream Family Pack")){
            price = 220.0;
        }
        else if(foodName.equals("Chocolate Bar")){
            price = 50.0;
        }

        return price;
    }


    static double foodOrder(String foodName, int quantity){
        double price = 0.0;

        if(foodName.equals("Bread Loaf")){
            return 45.0 * quantity;
        }
        else if(foodName.equals("Milk 1L")){
            return 60.0 * quantity;
        }
        else if(foodName.equals("Eggs Pack")){
            return 75.0 * quantity;
        }
        else if(foodName.equals("Banana Dozen")){
            return 55.0 * quantity;
        }
        else if(foodName.equals("Apple 1Kg")){
            return 180.0 * quantity;
        }
        else if(foodName.equals("Tomato 1Kg")){
            return 40.0 * quantity;
        }
        else if(foodName.equals("Potato 1Kg")){
            return 35.0 * quantity;
        }
        else if(foodName.equals("Onion 1Kg")){
            return 50.0 * quantity;
        }
        else if(foodName.equals("Cooking Oil 1L")){
            return 150.0 * quantity;
        }
        else if(foodName.equals("Rice 5Kg")){
            return 320.0 * quantity;
        }
        else if(foodName.equals("Wheat Flour 5Kg")){
            return 260.0 * quantity;
        }
        else if(foodName.equals("Sugar 1Kg")){
            return 45.0 * quantity;
        }
        else if(foodName.equals("Salt Packet")){
            return 20.0 * quantity;
        }
        else if(foodName.equals("Tea Powder 250g")){
            return 120.0 * quantity;
        }
        else if(foodName.equals("Coffee Powder 200g")){
            return 140.0 * quantity;
        }
        else if(foodName.equals("Biscuits Pack")){
            return 30.0 * quantity;
        }
        else if(foodName.equals("Maggi Noodles")){
            return 25.0 * quantity;
        }
        else if(foodName.equals("Soft Drink 2L")){
            return 95.0 * quantity;
        }
        else if(foodName.equals("Ice Cream Family Pack")){
            return 220.0 * quantity;
        }
        else if(foodName.equals("Chocolate Bar")){
            return 50.0 * quantity;
        }

        return price;
    }
}