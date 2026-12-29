package hust.soict.it1.aims.comparator;

import java.util.Comparator;
import hust.soict.it1.aims.media.Media;

public class MediaComparatorByTitleCost implements Comparator<Media> {
	public int compare(Media a, Media b) {
		if (a.getTitle().equals(b.getTitle())==true) 
			return -Double.compare(a.getCost(), b.getCost());
		return a.getTitle().compareToIgnoreCase(b.getTitle());
	}
}
