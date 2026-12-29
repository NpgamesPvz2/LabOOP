package hust.soict.it1.test.media;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import hust.soict.it1.aims.media.Book;
import hust.soict.it1.aims.media.CompactDisc;
import hust.soict.it1.aims.media.DigitalVideoDisc;
import hust.soict.it1.aims.media.Media;

public class TestSorting {

	public static void main(String[] args) {
		List<Media> mediae = new ArrayList<Media>();
		
		DigitalVideoDisc dvd = new DigitalVideoDisc("The Lion King",
				"Animation", "Roger Allers", 87, 19.95f);
		
		CompactDisc cd = new CompactDisc("dreamless wanderer",
				"EDM", "Camellia", 25.95f);
		
		Book book = new Book("Tuyen ngon cua Dang Cong San",
				"Manifesto", 18.99f);
		
		DigitalVideoDisc dvd1 = new DigitalVideoDisc("The Lion King",
				"Animation", "Roger Allers", 87, 24.95f);
		
		mediae.add(cd);
		mediae.add(dvd);
		mediae.add(book);
		mediae.add(dvd1);
		
		Collections.sort(mediae, Media.COMPARE_BY_TITLE_COST);
		
		for (Media m: mediae) {
			System.out.println(m.toString());
		}
		
		System.out.println();
		dvd.setCost(25f);
		Collections.sort(mediae, Media.COMPARE_BY_COST_TITLE);
		
		for (Media m: mediae) {
			System.out.println(m.toString());
		}
	}

}
