package hust.soict.it1.test.media;

import hust.soict.it1.aims.media.Book;
import hust.soict.it1.aims.media.DigitalVideoDisc;
import hust.soict.it1.aims.media.Track;

public class TestOverrideMethod {

	public static void main(String[] args) {
		DigitalVideoDisc media1 = new DigitalVideoDisc("The Lion King",
				"Animation", "Roger Allers", 87, 19.95f);
		
		Book media3 = new Book("Tuyen ngon cua Dang Cong San",
				"Manifesto", 18.99f);
		
		DigitalVideoDisc media2 = new DigitalVideoDisc("The Lion King",
				"Parody", "Adam Sandler",90, 0f);
		
		Track track = new Track("The Lion King",90);
		
		System.out.println(media1.equals(media3));
		System.out.println(media1.equals(media2));
		System.out.println(media2.equals(track));
	}

}
