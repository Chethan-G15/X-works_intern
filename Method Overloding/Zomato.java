class Zomato{
	static double foodOrder(String foodName){
    double price = 0.0;

    if(foodName == "Gobhi"){
        price = 110.0;
    }
    else if(foodName == "Biryani"){
        price = 210.5;
    }
    else if(foodName == "Pizza"){
        price = 299.0;
    }
    else if(foodName == "Burger"){
        price = 120.0;
    }
    else if(foodName == "Pasta"){
        price = 180.0;
    }
    else if(foodName == "Fried Rice"){
        price = 160.0;
    }
    else if(foodName == "Noodles"){
        price = 150.0;
    }
    else if(foodName == "Paneer Butter Masala"){
        price = 220.0;
    }
    else if(foodName == "Chicken Curry"){
        price = 240.0;
    }
    else if(foodName == "Mutton Curry"){
        price = 320.0;
    }
    else if(foodName == "Dosa"){
        price = 90.0;
    }
    else if(foodName == "Idli"){
        price = 60.0;
    }
    else if(foodName == "Vada"){
        price = 70.0;
    }
    else if(foodName == "Upma"){
        price = 80.0;
    }
    else if(foodName == "Poori"){
        price = 100.0;
    }
    else if(foodName == "Chapati"){
        price = 40.0;
    }
    else if(foodName == "Parotta"){
        price = 50.0;
    }
    else if(foodName == "Fish Fry"){
        price = 280.0;
    }
    else if(foodName == "Chicken Fry"){
        price = 260.0;
    }
    else if(foodName == "Egg Curry"){
        price = 140.0;
    }
    else if(foodName == "Omelette"){
        price = 60.0;
    }
    else if(foodName == "Sandwich"){
        price = 110.0;
    }
    else if(foodName == "French Fries"){
        price = 90.0;
    }
    else if(foodName == "Ice Cream"){
        price = 80.0;
    }
    else if(foodName == "Milkshake"){
        price = 120.0;
    }
    else if(foodName == "Cold Coffee"){
        price = 130.0;
    }
    else if(foodName == "Tea"){
        price = 20.0;
    }
    else if(foodName == "Coffee"){
        price = 30.0;
    }
    else if(foodName == "Lassi"){
        price = 70.0;
    }
    else if(foodName == "Pav Bhaji"){
        price = 150.0;
    }
    else if(foodName == "Chole Bhature"){
        price = 160.0;
    }
    else if(foodName == "Rajma Rice"){
        price = 140.0;
    }
    else if(foodName == "Dal Tadka"){
        price = 130.0;
    }
    else if(foodName == "Jeera Rice"){
        price = 120.0;
    }
    else if(foodName == "Veg Thali"){
        price = 200.0;
    }
    else if(foodName == "NonVeg Thali"){
        price = 300.0;
    }
    else if(foodName == "Spring Roll"){
        price = 140.0;
    }
    else if(foodName == "Manchurian"){
        price = 150.0;
    }
    else if(foodName == "Chilli Chicken"){
        price = 220.0;
    }
    else if(foodName == "Paneer Tikka"){
        price = 210.0;
    }
    else if(foodName == "Chicken Tikka"){
        price = 260.0;
    }
    else if(foodName == "Tandoori Chicken"){
        price = 350.0;
    }
    else if(foodName == "Hakka Noodles"){
        price = 170.0;
    }
    else if(foodName == "Schezwan Rice"){
        price = 180.0;
    }
    else if(foodName == "Veg Pulao"){
        price = 150.0;
    }
    else if(foodName == "Chicken Pulao"){
        price = 220.0;
    }
    else if(foodName == "Momos"){
        price = 130.0;
    }
    else if(foodName == "Paneer Roll"){
        price = 140.0;
    }
    else if(foodName == "Chicken Roll"){
        price = 160.0;
    }
    else if(foodName == "Shawarma"){
        price = 170.0;
    }
    else if(foodName == "Falooda"){
        price = 150.0;
    }
    else if(foodName == "Brownie"){
        price = 120.0;
    }
    else if(foodName == "Cake"){
        price = 200.0;
    }
    else if(foodName == "Donut"){
        price = 90.0;
    }
    else if(foodName == "Hot Dog"){
        price = 130.0;
    }
    else if(foodName == "Nachos"){
        price = 140.0;
    }
    else if(foodName == "Soup"){
        price = 100.0;
    }
    else if(foodName == "Salad"){
        price = 110.0;
    }

    return price;
}
	
	static double foodOrder(String foodName, int quantity){
    double price = 0.0;

    if(foodName == "Gobhi"){
        price = 110.0 * quantity;
        return price;
    }
    else if(foodName == "Biryani"){
        price = 210.5 * quantity;
        return price;
    }
    else if(foodName == "Pizza"){
        price = 299.0 * quantity;
        return price;
    }
    else if(foodName == "Burger"){
        price = 120.0 * quantity;
        return price;
    }
    else if(foodName == "Pasta"){
        price = 180.0 * quantity;
        return price;
    }
    else if(foodName == "Fried Rice"){
        price = 160.0 * quantity;
        return price;
    }
    else if(foodName == "Noodles"){
        price = 150.0 * quantity;
        return price;
    }
    else if(foodName == "Paneer Butter Masala"){
        price = 220.0 * quantity;
        return price;
    }
    else if(foodName == "Chicken Curry"){
        price = 240.0 * quantity;
        return price;
    }
    else if(foodName == "Mutton Curry"){
        price = 320.0 * quantity;
        return price;
    }
    else if(foodName == "Dosa"){
        price = 90.0 * quantity;
        return price;
    }
    else if(foodName == "Idli"){
        price = 60.0 * quantity;
        return price;
    }
    else if(foodName == "Vada"){
        price = 70.0 * quantity;
        return price;
    }
    else if(foodName == "Upma"){
        price = 80.0 * quantity;
        return price;
    }
    else if(foodName == "Poori"){
        price = 100.0 * quantity;
        return price;
    }
    else if(foodName == "Chapati"){
        price = 40.0 * quantity;
        return price;
    }
    else if(foodName == "Parotta"){
        price = 50.0 * quantity;
        return price;
    }
    else if(foodName == "Fish Fry"){
        price = 280.0 * quantity;
        return price;
    }
    else if(foodName == "Chicken Fry"){
        price = 260.0 * quantity;
        return price;
    }
    else if(foodName == "Egg Curry"){
        price = 140.0 * quantity;
        return price;
    }
    else if(foodName == "Omelette"){
        price = 60.0 * quantity;
        return price;
    }
    else if(foodName == "Sandwich"){
        price = 110.0 * quantity;
        return price;
    }
    else if(foodName == "French Fries"){
        price = 90.0 * quantity;
        return price;
    }
    else if(foodName == "Ice Cream"){
        price = 80.0 * quantity;
        return price;
    }
    else if(foodName == "Milkshake"){
        price = 120.0 * quantity;
        return price;
    }
    else if(foodName == "Cold Coffee"){
        price = 130.0 * quantity;
        return price;
    }
    else if(foodName == "Tea"){
        price = 20.0 * quantity;
        return price;
    }
    else if(foodName == "Coffee"){
        price = 30.0 * quantity;
        return price;
    }
    else if(foodName == "Lassi"){
        price = 70.0 * quantity;
        return price;
    }
    else if(foodName == "Pav Bhaji"){
        price = 150.0 * quantity;
        return price;
    }
    else if(foodName == "Chole Bhature"){
        price = 160.0 * quantity;
        return price;
    }
    else if(foodName == "Rajma Rice"){
        price = 140.0 * quantity;
        return price;
    }
    else if(foodName == "Dal Tadka"){
        price = 130.0 * quantity;
        return price;
    }
    else if(foodName == "Jeera Rice"){
        price = 120.0 * quantity;
        return price;
    }
    else if(foodName == "Veg Thali"){
        price = 200.0 * quantity;
        return price;
    }
    else if(foodName == "NonVeg Thali"){
        price = 300.0 * quantity;
        return price;
    }
    else if(foodName == "Spring Roll"){
        price = 140.0 * quantity;
        return price;
    }
    else if(foodName == "Manchurian"){
        price = 150.0 * quantity;
        return price;
    }
    else if(foodName == "Chilli Chicken"){
        price = 220.0 * quantity;
        return price;
    }
    else if(foodName == "Paneer Tikka"){
        price = 210.0 * quantity;
        return price;
    }
    else if(foodName == "Chicken Tikka"){
        price = 260.0 * quantity;
        return price;
    }
    else if(foodName == "Tandoori Chicken"){
        price = 350.0 * quantity;
        return price;
    }
    else if(foodName == "Hakka Noodles"){
        price = 170.0 * quantity;
        return price;
    }
    else if(foodName == "Schezwan Rice"){
        price = 180.0 * quantity;
        return price;
    }
    else if(foodName == "Veg Pulao"){
        price = 150.0 * quantity;
        return price;
    }
    else if(foodName == "Chicken Pulao"){
        price = 220.0 * quantity;
        return price;
    }
    else if(foodName == "Momos"){
        price = 130.0 * quantity;
        return price;
    }
    else if(foodName == "Paneer Roll"){
        price = 140.0 * quantity;
        return price;
    }
    else if(foodName == "Chicken Roll"){
        price = 160.0 * quantity;
        return price;
    }
    else if(foodName == "Shawarma"){
        price = 170.0 * quantity;
        return price;
    }
    else if(foodName == "Falooda"){
        price = 150.0 * quantity;
        return price;
    }
    else if(foodName == "Brownie"){
        price = 120.0 * quantity;
        return price;
    }
    else if(foodName == "Cake"){
        price = 200.0 * quantity;
        return price;
    }
    else if(foodName == "Donut"){
        price = 90.0 * quantity;
        return price;
    }
    else if(foodName == "Hot Dog"){
        price = 130.0 * quantity;
        return price;
    }
    else if(foodName == "Nachos"){
        price = 140.0 * quantity;
        return price;
    }
    else if(foodName == "Soup"){
        price = 100.0 * quantity;
        return price;
    }
    else if(foodName == "Salad"){
        price = 110.0 * quantity;
        return price;
    }

    return price;
}
	

}