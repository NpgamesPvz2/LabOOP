package hust.soict.it1.aims.cart;

import java.util.ArrayList;

import hust.soict.it1.aims.media.Media;

public class Cart {
	private ArrayList<Media> itemsOrdered = new ArrayList<Media>();
	
	public void addMedia(Media media) {
		itemsOrdered.add(media);
		System.out.println("This item has been added!");
	}
	
	public void removeMedia(Media media) {
		if (itemsOrdered.contains(media)==false) {
			System.out.println("This item doesn't exist!");
			return;
		}
		itemsOrdered.remove(media);
		System.out.println("This item has been removed!");
	}
	
	public float totalCost() {
		float sum = 0;
		for (Media i: itemsOrdered) {
			sum+=i.getCost();
		}
		return sum;
	}
	
	/*
	public static void printInfo(Media dvd) {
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
	*/
}
