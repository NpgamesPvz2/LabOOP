package hust.soict.it1.test.media;

import hust.soict.it1.aims.media.Media;
import java.util.ArrayList;
import java.util.List;
import hust.soict.it1.aims.media.Book;
import hust.soict.it1.aims.media.CompactDisc;
import hust.soict.it1.aims.media.DigitalVideoDisc;

public class TestPolymorphism {

	public static void main(String[] args) {
		List<Media> mediae = new ArrayList<Media>();
		
		DigitalVideoDisc dvd = new DigitalVideoDisc("The Lion King",
				"Animation", "Roger Allers", 87, 19.95f);
		
		CompactDisc cd = new CompactDisc("dreamless wanderer",
				"EDM", "Camellia", 24.95f);
		
		Book book = new Book("Tuyen ngon cua Dang Cong San",
				"Manifesto", 18.99f);
		
		mediae.add(cd);
		mediae.add(dvd);
		mediae.add(book);
		
		for (Media m: mediae) {
			System.out.println(m.toString());
		}
	}

}
