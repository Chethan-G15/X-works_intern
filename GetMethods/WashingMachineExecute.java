class WashingMachineExecute{
	public static void main(String[] mob){
		String brand = WashingMachine.getBrand();
		System.out.println("the Brand name is"+brand);
		String color = WashingMachine.getColour();
		System.out.println("The color of the brand is"+color);
		double price = WashingMachine.getPrice();
		System.out.println("The price of the brand is"+price);
	}
}