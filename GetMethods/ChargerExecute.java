class ChargerExecute{
	public static void main(String[] mob){
		String brand = Charger.getBrand();
		System.out.println("the Brand name is"+brand);
		String color = Charger.getColour();
		System.out.println("The color of the brand is"+color);
		double price = Charger.getPrice();
		System.out.println("The price of the brand is"+price);
	}
}