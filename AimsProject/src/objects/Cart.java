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
	
	public void addDigitalVideoDisc(DigitalVideoDisc... dvdList) {
		if (qtyOrdered+dvdList.length>MAX_NUMBERS_ORDERED) {
			System.out.println("The cart will be full!");
			return;
		}
		if (dvdList.length==0) {
			System.out.println("The list is empty!");
			return;
		}
		int j=0;
		for (int i=0;i<MAX_NUMBERS_ORDERED;++i) {
			if (itemsOrdered[i]==null) {
				itemsOrdered[i] = dvdList[j];
				++j;
				if (j==dvdList.length) {
					System.out.println("The discs have been added!");
					return;
				}
			}
		}
	}
	
	public void addDigitalVideoDisc(DigitalVideoDisc dvd1,DigitalVideoDisc dvd2) {
		if (qtyOrdered+2>MAX_NUMBERS_ORDERED) {
			System.out.println("The cart will be full!");
			return;
		}
		int j=0;
		for (int i=0;i<MAX_NUMBERS_ORDERED;++i) {
			if (itemsOrdered[i]==null) {
				if (j==0) itemsOrdered[i] = dvd1;
				else itemsOrdered[i] = dvd2;
				++j;
				if (j==2) {
					System.out.println("The discs have been added!");
					return;
				}
			}
		}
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
	
	public void print() {
		System.out.println("***********************CART***********************");
		System.out.println("Ordered Items:");
		int Num=0;
		float TotalCost=0;
		for (int i=0;i<MAX_NUMBERS_ORDERED;++i) {
			if (itemsOrdered[i]!=null) {
				++Num;
				DigitalVideoDisc dvd=itemsOrdered[i];
				System.out.println(Num+". DVD - "+dvd.getTitle()+" - "+dvd.getCategory() + " - "
				+ dvd.getDirector()+" - "+dvd.getLength()+": "+dvd.getCost()+" $");
				TotalCost+=dvd.getCost();
			}
		}
		System.out.println("Total cost: "+TotalCost);
		System.out.println("***************************************************");
	}
}
