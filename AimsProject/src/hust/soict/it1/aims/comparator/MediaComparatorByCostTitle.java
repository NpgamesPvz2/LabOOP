package hust.soict.it1.aims.comparator;

import java.util.Comparator;
import hust.soict.it1.aims.media.Media;

public class MediaComparatorByCostTitle implements Comparator<Media> {
	public int compare(Media a, Media b) {
		if (a.getCost()>b.getCost()) return -1;
		if (a.getCost()<b.getCost()) return 1;
		return a.getTitle().compareToIgnoreCase(b.getTitle());
	}
}
