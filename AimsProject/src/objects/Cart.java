package objects;

public class Cart {
	public static final int MAX_NUMBERS_ORDERED = 20;
	private DigitalVideoDisc itemsOrdered[] = new DigitalVideoDisc[MAX_NUMBERS_ORDERED];
	private int qtyOrdered = 0;
	
	public void addDigitalVideoDisc(DigitalVideoDisc disc) {
		for (int i=0;i<MAX_NUMBERS_ORDERED;++i) {
			if (itemsOrdered[i]==null) {
				itemsOrdered[i] = disc;
				++qtyOrdered;
				if (qtyOrdered==MAX_NUMBERS_ORDERED) {
					System.out.println("The cart is almost full!");
				}
				else {
					System.out.println("The disc has been added!");
				}
				return;
			}
		}
		System.out.println("The cart is already full!");
	}
	
	public void removeDigitalVideoDisc(DigitalVideoDisc disc) {
		for (int i=0;i<MAX_NUMBERS_ORDERED;++i) {
			if (itemsOrdered[i]==disc) {
				itemsOrdered[i] = null;
				--qtyOrdered;
				System.out.println("The disc has been removed!");
				return;
			}
		}
		System.out.println("Couldn't find the disc!");
	}
	
	public float totalCost() {
		float sum = 0;
		for (int i=0;i<MAX_NUMBERS_ORDERED;++i) {
			if (itemsOrdered[i]!=null) {
				sum += itemsOrdered[i].getCost();
			}
		}
		return sum;
	}
}
