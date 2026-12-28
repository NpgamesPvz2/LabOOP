package hust.soict.dsai.aims.cart;

import hust.soict.dsai.aims.disc.DigitalVideoDisc;

public class Cart {
	public static final int MAX_NUMBERS_ORDERED = 20;
	private DigitalVideoDisc itemsOrdered[] = new DigitalVideoDisc[MAX_NUMBERS_ORDERED];
	private int qtyOrdered = 0;
	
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
	
	public void removeDigitalVideoDisc(DigitalVideoDisc disc) {
		for (int i=0;i<MAX_NUMBERS_ORDERED;++i) {
			if (itemsOrdered[i]!=null&&itemsOrdered[i].equals(disc)) {
				--qtyOrdered;
				System.out.println("The disc has been removed!");
				for (int j=i+1;j<MAX_NUMBERS_ORDERED;++j) {
					itemsOrdered[j-1]=itemsOrdered[j];
				}
				itemsOrdered[MAX_NUMBERS_ORDERED-1]=null;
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
	
	public static void printInfo(DigitalVideoDisc dvd) {
		System.out.println("DVD - "+dvd.getTitle()+" - "+dvd.getCategory() + " - "
				+ dvd.getDirector()+" - "+dvd.getLength()+": "+dvd.getCost()+" $");
	}
	
	public void print() {
		System.out.println("***********************CART***********************");
		System.out.println("Ordered Items:");
		int Num=0;
		float TotalCost=0;
		for (int i=0;i<MAX_NUMBERS_ORDERED;++i) {
			if (itemsOrdered[i]!=null) {
				++Num;
				System.out.print(Num+". ");
				printInfo(itemsOrdered[i]);
				TotalCost+=itemsOrdered[i].getCost();
			}
		}
		System.out.println("Total cost: "+TotalCost);
		System.out.println("***************************************************");
	}
	
	public void searchByIdInCart(int id) {
		System.out.println("Results:");
		for (int i=MAX_NUMBERS_ORDERED-1;i>=0;--i) {
			if (itemsOrdered[i]!=null&&itemsOrdered[i].getId()==id) {
				printInfo(itemsOrdered[i]);
				return;
			}
		}
		System.out.println("No discs have been found!");
	}
	
	public void searchByTitleInCart(String title) {
		System.out.println("Results:");
		int Num=0;
		for (int i=MAX_NUMBERS_ORDERED-1;i>=0;--i) {
			if (itemsOrdered[i]!=null&&itemsOrdered[i].isMatch(title)) {
				++Num;
				System.out.print(Num+". ");
				printInfo(itemsOrdered[i]);
			}
		}
		if (Num==0) System.out.println("No discs have been found!");
	}
}
