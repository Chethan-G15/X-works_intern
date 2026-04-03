class Laays{
	public static void main(String[] snaks){
		//String chips[]={"Sugar","Spices and condiments","Onion powder","Garlic powder","Milk solids","Flavor enhancers"};
		//System.out.println(chips[0]+"\n"+chips[1]+"\n"+chips[2]+"\n"+chips[3]+"\n"+chips[4]+"\n"+chips[5]);

        /*String sugar = chips[0];
        System.out.println(sugar);

        String spices = chips[1];
        System.out.println(spices);

        String onionPowder = chips[2];
        System.out.println(onionPowder);

        String garlicPowder = chips[3];
        System.out.println(garlicPowder);

        String milkSolids = chips[4];
        System.out.println(milkSolids);

        String flavorEnhancers = chips[5];
        System.out.println(flavorEnhancers);*/
		
		String sugar = "Sugar";
String spicesCondiments = "Spices and condiments";
String onionPowder = "Onion powder";
String garlicPowder = "Garlic powder";
String milkSolids = "Milk solids";
String flavorEnhancers = "Flavor enhancers";

String chips[] = {
    sugar, spicesCondiments, onionPowder, garlicPowder, milkSolids, flavorEnhancers
};

for (String chip : chips) {
    System.out.println(chip);
}
		
	}
}