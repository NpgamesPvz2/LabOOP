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
	
	public static void printInfo(Media media) {
		System.out.println("Media - "+media.getTitle()+" - "+media.getCategory() +
				": "+media.getCost()+" $");
	}
	
	public void print() {
		System.out.println("***********************CART***********************");
		System.out.println("Ordered Items:");
		int Num=0;
		float TotalCost=0;
		for (Media m: itemsOrdered) {
			++Num;
			System.out.print(Num+". ");
			printInfo(m);
			TotalCost+=m.getCost();
		}
		System.out.println("Total cost: "+TotalCost);
		System.out.println("***************************************************");
	}
	
	public void searchByIdInCart(int id) {
		System.out.println("Results:");
		int Num=0;
		for (int i=itemsOrdered.size()-1;i>=0;--i) {
			if (itemsOrdered.get(i).getId()==id) {
				System.out.print((++Num)+". ");
				printInfo(itemsOrdered.get(i));
			}
		}
		if (Num==0) System.out.println("No discs have been found!");
	}
	
	public void searchByTitleInCart(String title) {
		System.out.println("Results:");
		int Num=0;
		for (int i=itemsOrdered.size()-1;i>=0;--i) {
			if (itemsOrdered.get(i).isMatch(title)==true) {
				System.out.print((++Num)+". ");
				printInfo(itemsOrdered.get(i));
			}
		}
		if (Num==0) System.out.println("No discs have been found!");
	}
}
