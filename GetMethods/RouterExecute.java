class RouterExecute{
	public static void main(String[] mob){
		String brand = Router.getBrand();
		System.out.println("the Brand name is"+brand);
		String color = Router.getColour();
		System.out.println("The color of the brand is"+color);
		double price = Router.getPrice();
		System.out.println("The price of the brand is"+price);
	}
}