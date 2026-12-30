package hust.soict.it1.aims;

import hust.soict.it1.aims.cart.Cart;
import hust.soict.it1.aims.exception.ComparisonException;
import hust.soict.it1.aims.exception.PlayerException;
import hust.soict.it1.aims.media.*;
import hust.soict.it1.aims.screen.*;
import hust.soict.it1.aims.store.Store;

public class Aims {

	public static void main(String[] args) throws PlayerException, ComparisonException {
		Store store = new Store();
		
		DigitalVideoDisc dvd = new DigitalVideoDisc("The Lion King",
				"Animation", "Roger Allers", 87, 19.95f);
		store.addMedia(dvd);
		
		CompactDisc cd = new CompactDisc("dreamless wanderer",
				"EDM", "Camellia", 24.95f);
		store.addMedia(cd);
		
		DigitalVideoDisc dvd1 = new DigitalVideoDisc("Avengers: Doomday",
				"Action", 69.95f);
		store.addMedia(dvd1);
		
		Book book = new Book("Tuyen ngon cua Dang Cong San",
				"Manifesto", 18.99f);
		store.addMedia(book);
		
		Book book1 = new Book("The Art Of Wars",
				"guide", 1.99f);
		store.addMedia(book1);
		
		Track track = new Track("dance on the mars",56);
		cd.addTrack(track);
		
		Cart cart = new Cart();
		new StoreScreen(store,cart);
	}
}
