package hust.soict.it1.aims;

import hust.soict.it1.aims.cart.Cart;
import hust.soict.it1.aims.media.DigitalVideoDisc;
import hust.soict.it1.aims.media.Book;
import hust.soict.it1.aims.media.CompactDisc;

public class Aims {

	public static void main(String[] args) {
		Cart anOrder = new Cart();
		
		DigitalVideoDisc media1 = new DigitalVideoDisc("The Lion King",
				"Animation", "Roger Allers", 87, 19.95f);
		anOrder.addMedia(media1);
		
		CompactDisc media2 = new CompactDisc("dreamless wanderer",
				"EDM", "Camellia", 24.95f);
		anOrder.addMedia(media2);
		
		Book media3 = new Book("Tuyen ngon cua Dang Cong San",
				"Manifesto", 18.99f);
		anOrder.addMedia(media3);
		
		DigitalVideoDisc media4 = new DigitalVideoDisc("The Lion King",
				"Parody", "Adam Sandler",90, 0f);
		anOrder.addMedia(media1);
		
		Object obj = new Object();
		
		System.out.println("Total Cost is: ");
		System.out.println(anOrder.totalCost());
		System.out.println();
		
		anOrder.removeMedia(media1);
		System.out.println("Total Cost is: ");
		System.out.println(anOrder.totalCost());
		System.out.println();
		
		anOrder.removeMedia(media1);
		System.out.println();
		
		System.out.println(media1.equals(media3));
		System.out.println(media1.equals(media4));
		System.out.println(media4.equals(obj));
	}

}
