class MonitorExecute{
	public static void main(String[] mob){
		String brand = Monitor.getBrand();
		System.out.println("the Brand name is"+brand);
		String color = Monitor.getColour();
		System.out.println("The color of the brand is"+color);
		double price = Monitor.getPrice();
		System.out.println("The price of the brand is"+price);
	}
}