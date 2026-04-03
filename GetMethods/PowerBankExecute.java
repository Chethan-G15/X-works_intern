class PowerBankExecute{
	public static void main(String[] mob){
		String brand = PowerBank.getBrand();
		System.out.println("the Brand name is"+brand);
		String color = PowerBank.getColour();
		System.out.println("The color of the brand is"+color);
		double price = PowerBank.getPrice();
		System.out.println("The price of the brand is"+price);
	}
}