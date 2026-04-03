class HelmetExecute{
	public static void main(String[] mob){
		String brand = Helmet.getBrand();
		System.out.println("the Brand name is"+brand);
		String color = Helmet.getColour();
		System.out.println("The color of the brand is"+color);
		double price = Helmet.getPrice();
		System.out.println("The price of the brand is"+price);
	}
}