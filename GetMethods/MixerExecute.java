class MixerExecute{
	public static void main(String[] mob){
		String brand = Mixer.getBrand();
		System.out.println("the Brand name is"+brand);
		String color = Mixer.getColour();
		System.out.println("The color of the brand is"+color);
		double price = Mixer.getPrice();
		System.out.println("The price of the brand is"+price);
	}
}