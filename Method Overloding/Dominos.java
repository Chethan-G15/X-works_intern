class Dominos {

    static double foodOrder(String foodName){
        double price = 0.0;

        if(foodName == "Margherita Pizza"){
            price = 199.0;
        }
        else if(foodName == "Farmhouse Pizza"){
            price = 349.0;
        }
        else if(foodName == "Peppy Paneer Pizza"){
            price = 329.0;
        }
        else if(foodName == "Veg Extravaganza"){
            price = 399.0;
        }
        else if(foodName == "Chicken Dominator"){
            price = 499.0;
        }
        else if(foodName == "Pepper Barbecue Chicken"){
            price = 429.0;
        }
        else if(foodName == "Cheese Burst Pizza"){
            price = 379.0;
        }
        else if(foodName == "Veg Burger Pizza"){
            price = 179.0;
        }
        else if(foodName == "Chicken Sausage Pizza"){
            price = 289.0;
        }
        else if(foodName == "Paneer Makhani Pizza"){
            price = 339.0;
        }
        else if(foodName == "Garlic Breadsticks"){
            price = 149.0;
        }
        else if(foodName == "Stuffed Garlic Bread"){
            price = 189.0;
        }
        else if(foodName == "Chicken Wings"){
            price = 229.0;
        }
        else if(foodName == "Veg Parcel"){
            price = 99.0;
        }
        else if(foodName == "Chicken Parcel"){
            price = 119.0;
        }
        else if(foodName == "Choco Lava Cake"){
            price = 109.0;
        }
        else if(foodName == "Butterscotch Mousse Cake"){
            price = 119.0;
        }
        else if(foodName == "Pepsi"){
            price = 60.0;
        }
        else if(foodName == "7Up"){
            price = 60.0;
        }
        else if(foodName == "Mirinda"){
            price = 60.0;
        }

        return price;
    }


    static double foodOrder(String foodName, int quantity){
        double price = 0.0;

        if(foodName == "Margherita Pizza"){
            price = 199.0 * quantity;
            return price;
        }
        else if(foodName == "Farmhouse Pizza"){
            price = 349.0 * quantity;
            return price;
        }
        else if(foodName == "Peppy Paneer Pizza"){
            price = 329.0 * quantity;
            return price;
        }
        else if(foodName == "Veg Extravaganza"){
            price = 399.0 * quantity;
            return price;
        }
        else if(foodName == "Chicken Dominator"){
            price = 499.0 * quantity;
            return price;
        }
        else if(foodName == "Pepper Barbecue Chicken"){
            price = 429.0 * quantity;
            return price;
        }
        else if(foodName == "Cheese Burst Pizza"){
            price = 379.0 * quantity;
            return price;
        }
        else if(foodName == "Veg Burger Pizza"){
            price = 179.0 * quantity;
            return price;
        }
        else if(foodName == "Chicken Sausage Pizza"){
            price = 289.0 * quantity;
            return price;
        }
        else if(foodName == "Paneer Makhani Pizza"){
            price = 339.0 * quantity;
            return price;
        }
        else if(foodName == "Garlic Breadsticks"){
            price = 149.0 * quantity;
            return price;
        }
        else if(foodName == "Stuffed Garlic Bread"){
            price = 189.0 * quantity;
            return price;
        }
        else if(foodName == "Chicken Wings"){
            price = 229.0 * quantity;
            return price;
        }
        else if(foodName == "Veg Parcel"){
            price = 99.0 * quantity;
            return price;
        }
        else if(foodName == "Chicken Parcel"){
            price = 119.0 * quantity;
            return price;
        }
        else if(foodName == "Choco Lava Cake"){
            price = 109.0 * quantity;
            return price;
        }
        else if(foodName == "Butterscotch Mousse Cake"){
            price = 119.0 * quantity;
            return price;
        }
        else if(foodName == "Pepsi"){
            price = 60.0 * quantity;
            return price;
        }
        else if(foodName == "7Up"){
            price = 60.0 * quantity;
            return price;
        }
        else if(foodName == "Mirinda"){
            price = 60.0 * quantity;
            return price;
        }

        return price;
    }
}